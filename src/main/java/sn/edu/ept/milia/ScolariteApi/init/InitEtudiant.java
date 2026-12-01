package sn.edu.ept.milia.ScolariteApi.init;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.entities.Genre;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RequiredArgsConstructor

@Component
public class InitEtudiant implements CommandLineRunner {


    private final EtudiantRepository etudiantRepository;

    @Override
    public void run(String... args) throws Exception {

        Long nbEtudiant = etudiantRepository.count();
        System.out.println("Nombre d'etudiant en base de données : " + nbEtudiant);

        if (nbEtudiant == 0) {
            System.out.println("Initialisation des etudiants");
            Etudiant e1 = new Etudiant();
            Etudiant e2 = new Etudiant();
            e1.setNom("Gueye");
            e1.setPrenom("Samba");
            e1.setAdresse("Thies");
            e1.setDateNaiss(LocalDate.of(2002, 10, 26));
            e1.setGenre(Genre.MASCULIN);
            e1.setDateModification(LocalDateTime.now());
            etudiantRepository.save(e1);
            System.out.println("Enregistrement de l'etudiant 1 réussie !!!");
            System.out.println("--------------------------------------------------");
            e2.setNom("Diop");
            e2.setPrenom("Abdoul");
            e2.setAdresse("Thies");
            e2.setDateNaiss(LocalDate.of(2002, 10, 26));
            e2.setGenre(Genre.MASCULIN);
            e2.setDateModification(LocalDateTime.now());
            etudiantRepository.save(e2);
            System.out.println("Enregistrement de l'etudiant 2 réussie !!!");
        }
    }
}
