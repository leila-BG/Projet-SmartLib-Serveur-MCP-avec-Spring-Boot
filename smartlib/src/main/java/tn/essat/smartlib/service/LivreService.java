package tn.essat.smartlib.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import tn.essat.smartlib.entity.Livre;
import tn.essat.smartlib.exception.ResourceNotFoundException;
import tn.essat.smartlib.repository.EmpruntRepository;
import tn.essat.smartlib.repository.LivreRepository;
import java.util.List;

@Service
public class LivreService {

    private final LivreRepository livreRepository;
    private final EmpruntRepository empruntRepository;

    public LivreService(LivreRepository livreRepository, EmpruntRepository empruntRepository) {
        this.livreRepository = livreRepository;
        this.empruntRepository = empruntRepository;
    }

    @Tool(name = "get_all_livres", description = "Retourne la liste de tous les livres du catalogue")
    public List<Livre> getAllLivres() {
        return livreRepository.findAll();
    }

    @Tool(name = "get_livre_by_id", description = "Retourne un livre a partir de son identifiant")
    public Livre getLivreById(@ToolParam(description = "Identifiant du livre") Long id) {
        return livreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livre introuvable : id=" + id));
    }

    @Tool(name = "search_livres", description = "Recherche des livres dont le titre ou l'auteur contient le mot-cle")
    public List<Livre> searchLivres(@ToolParam(description = "Mot-cle a chercher dans le titre ou l'auteur") String keyword) {
        return livreRepository.findByTitreContainingIgnoreCaseOrAuteurContainingIgnoreCase(keyword, keyword);
    }

    @Tool(name = "add_livre", description = "Ajoute un nouveau livre au catalogue")
    public Livre addLivre(
            @ToolParam(description = "ISBN unique du livre") String isbn,
            @ToolParam(description = "Titre du livre") String titre,
            @ToolParam(description = "Auteur du livre") String auteur,
            @ToolParam(description = "Nombre d'exemplaires disponibles") Integer nbExemplaires,
            @ToolParam(description = "Categorie du livre", required = false) String categorie) {
        if (isbn == null || isbn.isBlank()) throw new IllegalArgumentException("L'isbn est obligatoire");
        if (titre == null || titre.isBlank()) throw new IllegalArgumentException("Le titre est obligatoire");
        if (auteur == null || auteur.isBlank()) throw new IllegalArgumentException("L'auteur est obligatoire");
        if (nbExemplaires == null || nbExemplaires < 0)
            throw new IllegalArgumentException("nbExemplaires doit etre >= 0");
        if (livreRepository.existsByIsbn(isbn))
            throw new IllegalArgumentException("Un livre avec cet isbn existe deja : " + isbn);
        return livreRepository.save(new Livre(isbn, titre, auteur, categorie, nbExemplaires));
    }

    @Tool(name = "delete_livre", description = "Supprime un livre du catalogue")
    public String deleteLivre(@ToolParam(description = "Identifiant du livre a supprimer") Long id) {
        Livre livre = getLivreById(id);
        if (empruntRepository.existsByLivreId(id))
            throw new IllegalStateException("Impossible de supprimer : ce livre a des emprunts associes");
        livreRepository.delete(livre);
        return "Livre " + id + " supprime";
    }
}
