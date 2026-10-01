package daw2.dwes.morty1.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "personajes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 50)
    private String name;


    @Transient
    private String status = "Alive";

    @Column(name = "especie", length = 50)
    private String species;

    @Column(name = "genero", length = 10)
    private String gender;

    @Transient
    private String type = "";

    @Transient
    private Double weight;

    @Transient
    private Double height;

    @Transient
    private String image;
}