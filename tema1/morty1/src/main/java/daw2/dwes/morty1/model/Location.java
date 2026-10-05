package daw2.dwes.morty1.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "planetas")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 50)
    private String name;

    @Column(name = "tipo", length = 30)
    private String type;

    @Column(name = "habitantes_estimados")
    private Integer estimatedInhabitants;

    @Column(name = "clima", length = 50)
    private String dimension;
    @Column(name = "nivel_tecnologico")
    private Integer techLevel;

    @Column(name = "afiliacion_gobierno", length = 50)
    private String governmentAffiliation;
}