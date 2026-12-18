package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor
public class Employe extends Personne {

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    // hash bcrypt = 60 caracteres
    @Column(nullable = false, length = 60)
    private String motDePasse;

    private boolean actif = true;

    @OneToMany(mappedBy = "employe")
    private List<Affectation> affectations = new ArrayList<>();
}
