package tn.essat.smartlib.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.essat.smartlib.entity.Livre;
import tn.essat.smartlib.service.LivreService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    public record LivreRequest(String isbn, String titre, String auteur, Integer nbExemplaires, String categorie) {}

    private final LivreService livreService;

    public LivreController(LivreService livreService) { this.livreService = livreService; }

    @GetMapping
    public List<Livre> list(@RequestParam(required = false) String q) {
        return (q == null || q.isBlank()) ? livreService.getAllLivres() : livreService.searchLivres(q);
    }

    @GetMapping("/{id}")
    public Livre get(@PathVariable Long id) { return livreService.getLivreById(id); }

    @PostMapping
    public ResponseEntity<Livre> create(@RequestBody LivreRequest r) {
        Livre livre = livreService.addLivre(r.isbn(), r.titre(), r.auteur(), r.nbExemplaires(), r.categorie());
        return ResponseEntity.status(HttpStatus.CREATED).body(livre);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        return Map.of("message", livreService.deleteLivre(id));
    }
}
