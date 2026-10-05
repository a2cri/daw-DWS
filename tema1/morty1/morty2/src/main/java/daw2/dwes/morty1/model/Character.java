package daw2.dwes.morty1.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "personajes")
@Data
public class Character {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String name;

    @Column(name = "especie")
    private String species;

    @Column(name = "genero")
    private String gender;

    @Column(name = "dimension")
    private String dimension;

    //  usamos transient para que no lo busque en la base de datos
    @Transient
    private String status;
    @Transient
    private String type;
    @Transient
    private Double weight;
    @Transient
    private Double height;
    @Transient
    private String image;
    @Transient
    private Location location;

    @OneToMany(mappedBy = "character")
    private List<Episode> episodes;

    public Location getLocation() {
        if (episodes != null && !episodes.isEmpty()) {
            for (Episode episode : episodes) {
                if (episode.getLocation() != null) {
                    return episode.getLocation();
                }
            }
        }
        return null;
    }
}
