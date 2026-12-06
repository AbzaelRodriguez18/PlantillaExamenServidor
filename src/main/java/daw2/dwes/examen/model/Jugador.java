package daw2.dwes.examen.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "jugador")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Jugador {

    @Id
    private String dni;

    private String nombre;
    private Double salario;
    private int dorsal;

    // MANY TO ONE:
    // Muchos jugadores pueden pertenecer a un mismo equipo.
    //
    // LADO PROPIETARIO (EL IMPORTANTE):
    // Tiene @JoinColumn, por tanto aquí se encuentra la FK.
    // La columna equipo_id estará en la tabla jugador.
    //
    // Es el lado que controla la relación en la BBDD.
    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Equipo equipo;


    // ONE TO ONE:
    // Relación inversa con Equipo.capitan.
    //
    // mappedBy = "capitan" indica que Equipo es el propietario.
    // NO crea otra FK en jugador.
    // "capitan" es el nombre del atributo en la clase Equipo.
    @OneToOne(mappedBy = "capitan")
    private Equipo capitanEquipo;







    // MANY TO MANY:
    // Un jugador puede participar en muchos torneos.
    //
    // LADO PROPIETARIO:
    // @JoinTable crea la tabla intermedia.
    // jugador_torneo será el nombre de esa tabla.
    //
    // joinColumns = FK que apunta a JUGADOR.
    // inverseJoinColumns = FK que apunta a TORNEO.
    //
    // Este lado controla la relación.
    @ManyToMany
    @JoinTable(
            name = "jugador_torneo",

            joinColumns = @JoinColumn(name = "jugador_dni"),

            inverseJoinColumns = @JoinColumn(name = "torneo_id")
    )
    private List<Torneo> torneos = new ArrayList<>();
}
