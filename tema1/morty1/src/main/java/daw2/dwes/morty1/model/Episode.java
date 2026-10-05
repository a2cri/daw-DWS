package daw2.dwes.morty1.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "aventuras")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Episode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String name;

    @Column(name = "fecha", nullable = false)
    private LocalDate airDate;

    @Transient
    private String episodeCode = "S01E01";

    @Column(name = "planeta_id", nullable = false)
    private Integer planetId;

    @Column(name = "personaje_id", nullable = false)
    private Integer characterId;
}