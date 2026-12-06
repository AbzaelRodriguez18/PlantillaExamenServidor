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



    @OneToMany(mappedBy = "equipo")
    private List<Jugador> jugadores = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "capitan_dni")
    private Jugador capitan;

}