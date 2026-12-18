package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

// un employe peut travailler dans plusieurs boutiques, avec un role dans chacune
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"employe_id", "boutique_id", "date_debut"}))
@Getter @Setter @NoArgsConstructor
public class Affectation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Employe employe;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Boutique boutique;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    // null = toujours en poste
    private LocalDate dateFin;
}
