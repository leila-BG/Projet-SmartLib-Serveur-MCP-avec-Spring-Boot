package tn.essat.smartlib.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tn.essat.smartlib.entity.Adherent;
import tn.essat.smartlib.entity.Emprunt;
import tn.essat.smartlib.entity.Livre;
import tn.essat.smartlib.repository.AdherentRepository;
import tn.essat.smartlib.repository.EmpruntRepository;
import tn.essat.smartlib.repository.LivreRepository;
import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(LivreRepository livres, AdherentRepository adherents, EmpruntRepository emprunts) {
        return args -> {
            if (livres.count() > 0) return; // base H2 fichier : on n'insere qu'une seule fois

            Livre l1 = livres.save(new Livre("978-2-07-040850-4", "Le Petit Prince", "Antoine de Saint-Exupery", "Roman", 3));
            Livre l2 = livres.save(new Livre("978-0-13-468599-1", "Effective Java", "Joshua Bloch", "Informatique", 2));
            Livre l3 = livres.save(new Livre("978-0-13-235088-4", "Clean Code", "Robert C. Martin", "Informatique", 2));
            livres.save(new Livre("978-2-07-036002-4", "L'Etranger", "Albert Camus", "Roman", 1));
            livres.save(new Livre("978-1-61729-120-5", "Spring in Action", "Craig Walls", "Informatique", 4));

            Adherent a1 = adherents.save(new Adherent("Ben Ali", "Sami", "sami.benali@essat.tn"));
            Adherent a2 = adherents.save(new Adherent("Trabelsi", "Amira", "amira.trabelsi@essat.tn"));
            adherents.save(new Adherent("Gharbi", "Yassine", "yassine.gharbi@essat.tn"));

            emprunts.save(new Emprunt(l1, a1, LocalDate.now().minusDays(10), null));
            emprunts.save(new Emprunt(l2, a2, LocalDate.now().minusDays(7), null));
            emprunts.save(new Emprunt(l3, a1, LocalDate.now().minusDays(20), LocalDate.now().minusDays(5))); // deja rendu
        };
    }
}
