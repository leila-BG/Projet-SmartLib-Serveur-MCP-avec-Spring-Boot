package tn.essat.smartlib.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.essat.smartlib.entity.Emprunt;
import tn.essat.smartlib.service.EmpruntService;

@RestController
@RequestMapping("/api/emprunts")
public class EmpruntController {

    public record EmpruntRequest(Long adherentId, Long livreId) {}

    private final EmpruntService empruntService;

    public EmpruntController(EmpruntService empruntService) { this.empruntService = empruntService; }

    @PostMapping
    public ResponseEntity<Emprunt> emprunter(@RequestBody EmpruntRequest r) {
        Emprunt e = empruntService.emprunterLivre(r.adherentId(), r.livreId());
        return ResponseEntity.status(HttpStatus.CREATED).body(e);
    }

    @PutMapping("/{id}/retour")
    public Emprunt retourner(@PathVariable Long id) { return empruntService.retournerLivre(id); }
}
