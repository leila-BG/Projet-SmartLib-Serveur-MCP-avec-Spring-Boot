package tn.essat.smartlib.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import tn.essat.smartlib.entity.Adherent;
import tn.essat.smartlib.entity.Emprunt;
import tn.essat.smartlib.entity.Livre;
import tn.essat.smartlib.exception.ResourceNotFoundException;
import tn.essat.smartlib.repository.AdherentRepository;
import tn.essat.smartlib.repository.EmpruntRepository;
import tn.essat.smartlib.repository.LivreRepository;
import java.time.LocalDate;
import java.util.List;

@Service
public class EmpruntService {

    private final EmpruntRepository empruntRepository;
    private final LivreRepository livreRepository;
    private final AdherentRepository adherentRepository;

    public EmpruntService(EmpruntRepository empruntRepository, LivreRepository livreRepository, AdherentRepository adherentRepository) {

        this.empruntRepository = empruntRepository;
        this.livreRepository = livreRepository;
        this.adherentRepository = adherentRepository;
    }


    @Tool(name = "emprunter_livre", description = "Enregistre l'emprunt d'un livre par un adherent")
    public Emprunt emprunterLivre(@ToolParam(description = "Identifiant de l'adherent") Long adherentId, @ToolParam(description = "Identifiant du livre") Long livreId) {

        Adherent adherent = adherentRepository.findById(adherentId).orElseThrow(() -> new ResourceNotFoundException("Adherent introuvable : id=" + adherentId));
        Livre livre = livreRepository.findById(livreId).orElseThrow(() -> new ResourceNotFoundException("Livre introuvable : id=" + livreId));

        // Regle metier : il faut qu'il reste au moins un exemplaire disponible
        long sortis = empruntRepository.countByLivreIdAndDateRetourIsNull(livreId);
        if (sortis >= livre.getNbExemplaires()) throw new IllegalStateException("Aucun exemplaire disponible pour le livre : " + livre.getTitre());
        return empruntRepository.save(new Emprunt(livre, adherent, LocalDate.now(), null));
    }


    @Tool(name = "retourner_livre", description = "Enregistre le retour d'un livre emprunte")
    public Emprunt retournerLivre(@ToolParam(description = "Identifiant de l'emprunt") Long empruntId) {

        Emprunt emprunt = empruntRepository.findById(empruntId).orElseThrow(() -> new ResourceNotFoundException("Emprunt introuvable : id=" + empruntId));
        if (emprunt.getDateRetour() != null) throw new IllegalStateException("Ce livre a deja ete rendu");
        emprunt.setDateRetour(LocalDate.now());
        return empruntRepository.save(emprunt);
    }


    @Tool(name = "get_emprunts_adherent", description = "Retourne tous les emprunts d'un adherent")
    public List<Emprunt> getEmpruntsAdherent(@ToolParam(description = "Identifiant de l'adherent") Long adherentId) {

        if (!adherentRepository.existsById(adherentId)) throw new ResourceNotFoundException("Adherent introuvable : id=" + adherentId);
        return empruntRepository.findByAdherentId(adherentId);
    }
}
