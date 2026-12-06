package tn.essat.smartlib.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import tn.essat.smartlib.entity.Adherent;
import tn.essat.smartlib.repository.AdherentRepository;
import java.util.List;

@Service
public class AdherentService {

    private final AdherentRepository adherentRepository;

    public AdherentService(AdherentRepository adherentRepository) {
        this.adherentRepository = adherentRepository;
    }

    @Tool(name = "get_all_adherents", description = "Retourne la liste de tous les adherents")
    public List<Adherent> getAllAdherents() {
        return adherentRepository.findAll();
    }

    @Tool(name = "add_adherent", description = "Inscrit un nouvel adherent a la bibliotheque")
    public Adherent addAdherent(
            @ToolParam(description = "Nom de l'adherent") String nom,
            @ToolParam(description = "Prenom de l'adherent") String prenom,
            @ToolParam(description = "Email unique de l'adherent") String email) {
        if (nom == null || nom.isBlank()) throw new IllegalArgumentException("Le nom est obligatoire");
        if (prenom == null || prenom.isBlank()) throw new IllegalArgumentException("Le prenom est obligatoire");
        if (email == null || email.isBlank()) throw new IllegalArgumentException("L'email est obligatoire");
        if (adherentRepository.existsByEmail(email))
            throw new IllegalArgumentException("Un adherent avec cet email existe deja : " + email);
        return adherentRepository.save(new Adherent(nom, prenom, email));
    }
}
