package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

// un film est un produit avec des infos en plus
@Entity
@Getter @Setter @NoArgsConstructor
public class Film extends Produit {

    private Integer anneeSortie;
    private Integer duree;   // en minutes
    private String langue;

    @ManyToMany
    @JoinTable(name = "film_acteur",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "acteur_id"))
    private Set<Acteur> acteurs = new HashSet<>();
}
