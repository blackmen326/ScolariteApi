package sn.edu.ept.milia.ScolariteApi.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

@Getter
@Setter
@Entity
@Table(name = "apprenant")
public class Etudiant {
    @Schema(
            description = "Indentifiant de l'étudiant",
            example = "3"
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(
            description = "Nom de l'étudiant",
            example = "Gueye"
    )

    private String nom;

    @Schema(
            description = "Prénom de l'étudiant",
            example = "Samba"
    )
    private String prenom;

    @Schema(
            description = "Adresse de l'étudiant",
            example = "Thiés"
    )
    private String adresse;

    private LocalDate dateNaiss;

    @Transient
    private Integer age;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @Schema(
            description = "Numero de telephone de l'étudiant ou d'un de ses parents",
            example = "+221 XX XXX XX XX"
    )
    @Column(unique = true)
    private String numeroTelephone;

    private LocalDateTime dateModification;

    private LocalDateTime dateCreation;

    @Column(name = "senegalais", nullable = false)
    private Boolean isSenegalais;

    @Schema(
            description = "Email de l'étudiant ",
            example = "nom.prenom@ept.edu.sn"
    )
    @Column(unique = true)
    private String email;

    private String motDePasse;

    @Override
    public String toString() {
        return "id: "+id+" ; prenom: " +prenom+" ; date_naissance: "+dateNaiss+
                " ; senegalais= "+isSenegalais+" ; genre= "+genre+" ; email : "+email+
                " ; mot de passe :"+motDePasse;
    }

    @PrePersist
    public void onCreate(){
        dateCreation = LocalDateTime.now();
        dateModification = dateCreation;
    }

    @PreUpdate
    public void onUpdate(){
        dateModification = LocalDateTime.now();
    }

    @PostLoad
    public void calculAge(){
        if (dateNaiss != null){
            age= Period.between(dateNaiss,LocalDate.now()).getYears();
        }
    }

}
