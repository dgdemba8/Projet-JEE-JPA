package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Getter @Setter @NoArgsConstructor
public class Location extends Operation {

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Exemplaire exemplaire;

    @Column(nullable = false)
    private LocalDate dateRetourPrevue;

    // null tant que le client n'a pas rendu
    private LocalDateTime dateRetour;

    // prix au moment de la location
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal prix;


    @PrePersist
    @PreUpdate
    void verifier() {
        if (getClient() == null)
            throw new IllegalStateException("Il faut un client pour une location");

        // l'exemplaire doit etre dans la meme boutique
        Long b = exemplaire.getStock().getBoutique().getId();
        if (!Objects.equals(b, getBoutique().getId()))
            throw new IllegalStateException("Cet exemplaire n'est pas dans cette boutique");
    }
}
