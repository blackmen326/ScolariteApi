package sn.edu.ept.milia.ScolariteApi.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "etudiant")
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

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @Schema(
            description = "Numero de telephone de l'étudiant ou d'un de ses parents",
            example = "+221 XX XXX XX XX"
    )
    private String numeroTelephone;

    private LocalDateTime dateModification;

    private Boolean isSenegalais;

    @Schema(
            description = "Email de l'étudiant ",
            example = "nom.prenom@ept.edu.sn"
    )
    private String email;

    private String motDePasse;

    @Override
    public String toString() {
        return "id: "+id+" ; prenom: " +prenom+" ; date_naissance: "+dateNaiss+ " ; senegalais= "+isSenegalais+" ; genre= "+genre+" ; email : "+email+ " ; mot de passe :"+motDePasse;
    }

}
