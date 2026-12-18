package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter @Setter @NoArgsConstructor
public class Client extends Personne {

    private boolean actif = true;

    // les boutiques ou il est inscrit
    @ManyToMany
    @JoinTable(name = "client_boutique",
            joinColumns = @JoinColumn(name = "client_id"),
            inverseJoinColumns = @JoinColumn(name = "boutique_id"))
    private Set<Boutique> boutiques = new HashSet<>();
}
