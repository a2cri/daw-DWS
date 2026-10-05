package daw2.dwes.morty1.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "aventuras")
@Data
public class Episode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "descripcion")
    private String name;

    @Transient
    private String airDate;

    @Transient
    private String episodeCode;

    @ManyToOne
    @JoinColumn(name = "personaje_id")
    private Character character;

    @ManyToOne
    @JoinColumn(name = "planeta_id")
    private Location location;

    // Método auxiliar para que el HTML pueda hacer ${episode.characters} sin romper nada
    public List<Character> getCharacters() {
        return character != null ? List.of(character) : null;
    }
}