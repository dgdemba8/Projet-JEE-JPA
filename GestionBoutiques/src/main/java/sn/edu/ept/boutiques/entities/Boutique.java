package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
// pas deux boutiques du meme nom dans une enseigne
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"enseigne_id", "nom"}))
@Getter @Setter @NoArgsConstructor
public class Boutique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    private String telephone;

    @Embedded
    private Adresse adresse;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Enseigne enseigne;


    @OneToMany(mappedBy = "boutique")
    private List<Stock> stocks = new ArrayList<>();

    @OneToMany(mappedBy = "boutique")
    private List<Affectation> affectations = new ArrayList<>();
}
