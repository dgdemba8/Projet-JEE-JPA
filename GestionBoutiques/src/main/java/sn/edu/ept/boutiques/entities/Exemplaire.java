package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;

// pour la location il faut savoir quel exemplaire est sorti
@Entity
@Getter @Setter @NoArgsConstructor
public class Exemplaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String codeBarre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EtatExemplaire etat = EtatExemplaire.DISPONIBLE;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Stock stock;
}
