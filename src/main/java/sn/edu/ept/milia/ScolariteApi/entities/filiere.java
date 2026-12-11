package sn.edu.ept.milia.ScolariteApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter@Setter
@Entity
@Table(name = "filiere")
public class filiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String libelle;

    private String description;

    private Contact contact;

    @JoinColumn(nullable = false)
    @ManyToOne
    private Departement departement;
}
