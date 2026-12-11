package sn.edu.ept.milia.ScolariteApi.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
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

    @Schema(description = "Nom de l'étudiant", example = "Gueye")
    private String nom;


    @Schema(description = "Prénom de l'étudiant", example = "Samba")
    private String prenom;


    @Embedded
    private Contact contact;

    private LocalDate dateNaiss;

    @Transient
    private Integer age;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    private LocalDateTime dateModification;

    private LocalDateTime dateCreation;

    @Column(name = "senegalais", nullable = false)
    private Boolean isSenegalais;

    private String motDePasse;

    @JsonIgnore
    @OneToOne(mappedBy = "etudiant", fetch = FetchType.EAGER)
    private Carte carte;



    @Override
    public String toString() {
        return "id: "+id+" ; prenom: " +prenom+" ; date_naissance: "+dateNaiss+
                " ; senegalais= "+isSenegalais+" ; genre= "+genre+" ; email : "+contact.getEmail()+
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
