package daw2.dwes.examen.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    @ManyToOne
    @JoinColumn(name="equipo_id")
    private Equipo equipo;

    @OneToOne(mappedBy = "capitan")
    private Equipo capitanEquipo;
}