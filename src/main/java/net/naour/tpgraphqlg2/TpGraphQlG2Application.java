package net.naour.tpgraphqlg2;

import net.naour.tpgraphqlg2.enums.Genre;
import net.naour.tpgraphqlg2.model.Etudiant;
import net.naour.tpgraphqlg2.repoitories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpGraphQlG2Application implements CommandLineRunner {

    @Autowired
    private EtudiantRepository etudiantRepository;


    public static void main(String[] args) {
        SpringApplication.run(TpGraphQlG2Application.class, args);
    }



    @Override
    public void run(String... args) throws Exception {





        etudiantRepository.save(Etudiant.builder()
                .nom("Houssam")
                .prenom("Chekkal")
                .genre(Genre.HOMME)
                .build());

        etudiantRepository.save(Etudiant.builder()
                .nom("Dris")
                .prenom("Naour")
                .genre(Genre.HOMME)
                .build());

        etudiantRepository.save(Etudiant.builder()
                .nom("doha")
                .prenom("Zwina")
                .genre(Genre.FEMME)
                .build());
    }
}

