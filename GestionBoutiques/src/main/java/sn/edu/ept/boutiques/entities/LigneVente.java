package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Getter @Setter @NoArgsConstructor
public class LigneVente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Vente vente;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Stock stock;

    @Column(nullable = false)
    private int quantite;

    // prix au moment de la vente
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal prixUnitaire;


    // on ne vend que ce qui est dans le stock de la boutique
    @PrePersist
    @PreUpdate
    void verifier() {
        Long b = stock.getBoutique().getId();
        if (!Objects.equals(b, vente.getBoutique().getId()))
            throw new IllegalStateException("Ce produit n'est pas dans le stock de la boutique");
    }
}
