package sn.edu.ept.milia.ScolariteApi.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Carte;
import sn.edu.ept.milia.ScolariteApi.entities.Contact;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.entities.Genre;
import sn.edu.ept.milia.ScolariteApi.repositories.CarteRepository;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Slf4j
@Order(4)
@Profile({"dev", "test"})
@RequiredArgsConstructor
@Component
public class InitEtudiant implements CommandLineRunner {

    private final EtudiantRepository etudiantRepository;

    private final CarteRepository carteRepository;

    @Value("${tests.nbEtudiants}")
    private Integer nbEtudiantsToCreate;

    @Value("${tests.tauxHomme}")
    private Double tauxHomme;

    @Value("${tests.tauxSN}")
    private Double tauxSN;

    @Override
    public void run(String... args) throws Exception {

        log.debug("Début Initialisation des étudiants");

        long nbEtudiantEnBase = etudiantRepository.count();
        log.info("Le nombre d'étudiants en base est : {}",nbEtudiantEnBase);
        if(nbEtudiantEnBase==0) {
            log.warn("Pas d'étudiant en base de données");
            log.warn("Début creation automatique de {} étudiants",nbEtudiantsToCreate);
            for (int i = 0; i < nbEtudiantsToCreate; i++) {
                Etudiant e=generateEtudiant();
                etudiantRepository.save(e);
                log.info("Etudiant généré : {}",e);
            }
        }else{
            log.warn("Il existe déja des étudiant en base, pas d'initialisation");
        }

        Etudiant eAvecCarte=generateEtudiant();
        LocalDate debut = LocalDate.now();
        LocalDate fin = LocalDate.of(2027,11,13);
        Carte carte = Carte.builder()
                .numero("2026AER")
                .dateEmission(debut)
                .dateExpiration(fin)
                .etudiant(eAvecCarte)
                .build();

        etudiantRepository.save(eAvecCarte);
        carteRepository.save(carte);
    }

    private Etudiant generateEtudiant() {
        log.debug("Creation aleatoire d'un etudiant");
        Etudiant e = new Etudiant();
        String[] nomsTab;
        String[] prenomsTab;
        Genre genre;
        if(Math.random()<tauxSN){
            e.setIsSenegalais(true);
            nomsTab=DataGenUtils.NOMS_SN;
            if(Math.random()<tauxHomme){
                prenomsTab=DataGenUtils.PRENOMS_H_SN;
                genre=Genre.MASCULIN;
            }else{
                prenomsTab=DataGenUtils.PRENOMS_F_SN;
                genre=Genre.FEMININ;
            }
        }else{
            e.setIsSenegalais(false);
            nomsTab=DataGenUtils.NOMS_AFR;
            if(Math.random()<tauxHomme){
                prenomsTab=DataGenUtils.PRENOMS_H_AFR;
                genre=Genre.MASCULIN;
            }else{
                prenomsTab=DataGenUtils.PRENOMS_F_AFR;
                genre=Genre.FEMININ;
            }
        }
        String prenomEtudiant = randomValue(prenomsTab);
        e.setPrenom(prenomEtudiant);
        String nomEtudiant = randomValue(nomsTab);
        e.setNom(nomEtudiant);
        e.setDateNaiss(genererDateNaissance());

        e.setGenre(genre);
        Contact contact = new Contact();
        contact.setEmail(genererEmail(nomEtudiant,prenomEtudiant));
        e.setContact(contact);
        e.setMotDePasse("Change it");
        return e;
    }

    private String randomValue(String[] tab){
        Random random=new Random();
        int pos=random.nextInt(tab.length);
        return tab[pos];
    }

    private LocalDate genererDateNaissance() {
        Random random= new Random();

        LocalDate aujourdHui = LocalDate.now();

        LocalDate dateDebut = aujourdHui.minusYears(35).plusDays(1);
        LocalDate dateFin = aujourdHui.minusYears(22);

        long min = dateDebut.toEpochDay();
        long max = dateFin.toEpochDay();

        long jourAleatoire = min + random.nextLong(max - min + 1);

        return LocalDate.ofEpochDay(jourAleatoire);
    }

    private List<String> emails = new ArrayList<>();

    private String genererEmail(String nom, String prenom) {
        String champs1 = prenom.charAt(0) + nom;
        champs1 = champs1.replaceAll("\\s+", "").toLowerCase();
        champs1 = champs1.replaceAll("[éèê]", "e");
        champs1 = champs1.replaceAll("[â]", "a");
        champs1 = champs1.replaceAll("[ô]", "o");
        champs1 = champs1.replaceAll("[î]", "i");


        String email = champs1 + "@ept.edu.sn";
        int i = 1;
        while (emails.contains(email)) {
            email = champs1 + i + "@ept.edu.sn";
            i++;
        }
        emails.add(email);
        return email;
    }

    private String genererMotDePasse() {
        String password = "";
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        for (int i = 0; i < 5; i++) {
            int index = (int) (Math.random() * caracteres.length());
            password += caracteres.charAt(index);
        }
        return password;
    }


}
