package mk.ukim.finki.emtlab1.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Host {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String surname;

    @ManyToOne
    private Country country;
}