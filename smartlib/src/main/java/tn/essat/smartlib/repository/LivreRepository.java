package tn.essat.smartlib.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.essat.smartlib.entity.Livre;
import java.util.List;

public interface LivreRepository extends JpaRepository<Livre, Long> {
    boolean existsByIsbn(String isbn);
    List<Livre> findByTitreContainingIgnoreCaseOrAuteurContainingIgnoreCase(String titre, String auteur);
}
