package tn.essat.smartlib.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.essat.smartlib.entity.Emprunt;
import java.util.List;

public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
    List<Emprunt> findByAdherentId(Long adherentId);
    boolean existsByLivreId(Long livreId);
    long countByLivreIdAndDateRetourIsNull(Long livreId); // exemplaires actuellement sortis
}
