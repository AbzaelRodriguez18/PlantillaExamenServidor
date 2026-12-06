package daw2.dwes.examen.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "torneo")
@Getter
@Setter
public class Torneo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    // MANY TO MANY:
    // Un torneo puede tener muchos jugadores.
    //
    // LADO INVERSO:
    // mappedBy = "torneos" indica que Jugador
    // es el propietario de la relación.
    //
    // "torneos" es el nombre del atributo en Jugador.
    //
    // NO crea otra tabla intermedia.
    @ManyToMany(mappedBy = "torneos")
    private List<Jugador> jugadores = new ArrayList<>();
}