package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;

// pas de table a part, les colonnes vont dans la table qui l'utilise
@Embeddable
@Getter @Setter @NoArgsConstructor
public class Adresse {

    private String rue;
    private String codePostal;
    private String ville;
    private String pays;
}
