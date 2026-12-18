package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;

// ce que tout le monde a en commun (client, employe, proprietaire)
@MappedSuperclass
@Getter @Setter @NoArgsConstructor
public abstract class Personne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private String nom;

    @Column(unique = true)
    private String email;

    private String telephone;

    @Embedded
    private Adresse adresse;
}
