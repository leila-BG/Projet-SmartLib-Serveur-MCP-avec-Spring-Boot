package tn.essat.smartlib.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.essat.smartlib.entity.Adherent;

public interface AdherentRepository extends JpaRepository<Adherent, Long> {
    boolean existsByEmail(String email);
}
