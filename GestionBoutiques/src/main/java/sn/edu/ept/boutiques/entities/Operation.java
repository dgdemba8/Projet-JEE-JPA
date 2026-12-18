package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// partie commune a une vente et a une location
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Getter @Setter @NoArgsConstructor
public abstract class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // numero de facture
    @Column(nullable = false, unique = true, length = 30)
    private String numero;

    @Column(nullable = false)
    private LocalDateTime dateOperation;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Boutique boutique;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Employe employe;

    // peut etre null pour une vente (client de passage)
    @ManyToOne(fetch = FetchType.LAZY)
    private Client client;

    @OneToMany(mappedBy = "operation", cascade = CascadeType.ALL)
    private List<Paiement> paiements = new ArrayList<>();
}
