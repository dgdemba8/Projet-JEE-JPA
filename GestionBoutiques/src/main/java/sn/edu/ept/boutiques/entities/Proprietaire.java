package sn.edu.ept.boutiques.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor
public class Proprietaire extends Personne {

    @OneToMany(mappedBy = "proprietaire")
    private List<Enseigne> enseignes = new ArrayList<>();
}
