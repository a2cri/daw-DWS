package daw2.dwes.morty1.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "planetas")
@Data
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String name;

    @Column(name = "tipo")
    private String type;

    @Column(name = "clima")
    private String dimension;

    @OneToMany(mappedBy = "location")
    private List<Episode> episodes;

    // Método auxiliar para que el HTML pueda hacer ${location.characters} sin romper nada
    public List<Character> getCharacters() {
        if (episodes == null) return null;
        return episodes.stream()
                .map(Episode::getCharacter)
                .filter(java.util.Objects::nonNull)
                .distinct()
                .toList();
    }
}