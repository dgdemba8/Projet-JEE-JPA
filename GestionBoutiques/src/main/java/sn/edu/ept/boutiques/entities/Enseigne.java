package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor
public class Enseigne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Proprietaire proprietaire;

    @OneToMany(mappedBy = "enseigne")
    private List<Boutique> boutiques = new ArrayList<>();
}
