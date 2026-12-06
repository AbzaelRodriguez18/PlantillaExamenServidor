package daw2.dwes.examen.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "equipo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private LocalDate fechaFundacion;
    private String liga;


    // ONE TO MANY:
    // Un equipo puede tener muchos jugadores.
    //
    // mappedBy = "equipo" indica que Jugador es el propietario.
    // "equipo" es el nombre del atributo en la clase Jugador.
    //
    // NO crea una FK en equipo.
    // La FK está en jugador (equipo_id).
    @OneToMany(mappedBy = "equipo")
    private List<Jugador> jugadores = new ArrayList<>();


    // ONE TO ONE:
    // Un equipo tiene un capitán.
    //
    // LADO PROPIETARIO:
    // Tiene @JoinColumn, por tanto la FK está en equipo.
    // La columna capitan_dni referencia a jugador.dni.
    //
    // Este lado controla la relación.
    @OneToOne
    @JoinColumn(name = "capitan_dni")
    private Jugador capitan;

}
