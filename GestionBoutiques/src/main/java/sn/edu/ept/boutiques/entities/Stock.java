package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// un produit dans une boutique : chaque boutique a sa quantite et ses prix
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"boutique_id", "produit_id"}))
@Getter @Setter @NoArgsConstructor
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Boutique boutique;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Produit produit;

    // quantite a vendre (la location passe par les exemplaires)
    @Column(nullable = false)
    private int quantite;


    // null si le produit n'est pas a vendre / pas a louer
    @Column(precision = 12, scale = 2)
    private BigDecimal prixVente;

    @Column(precision = 12, scale = 2)
    private BigDecimal prixLocation;

    @OneToMany(mappedBy = "stock")
    private List<Exemplaire> exemplaires = new ArrayList<>();
}
