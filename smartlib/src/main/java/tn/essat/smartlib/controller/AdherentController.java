package tn.essat.smartlib.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.essat.smartlib.entity.Adherent;
import tn.essat.smartlib.entity.Emprunt;
import tn.essat.smartlib.service.AdherentService;
import tn.essat.smartlib.service.EmpruntService;
import java.util.List;

@RestController
@RequestMapping("/api/adherents")
public class AdherentController {

    public record AdherentRequest(String nom, String prenom, String email) {}

    private final AdherentService adherentService;
    private final EmpruntService empruntService;

    public AdherentController(AdherentService adherentService, EmpruntService empruntService) {
        this.adherentService = adherentService;
        this.empruntService = empruntService;
    }

    @GetMapping
    public List<Adherent> list() { return adherentService.getAllAdherents(); }

    @PostMapping
    public ResponseEntity<Adherent> create(@RequestBody AdherentRequest r) {
        Adherent a = adherentService.addAdherent(r.nom(), r.prenom(), r.email());
        return ResponseEntity.status(HttpStatus.CREATED).body(a);
    }

    @GetMapping("/{id}/emprunts")
    public List<Emprunt> emprunts(@PathVariable Long id) { return empruntService.getEmpruntsAdherent(id); }
}
