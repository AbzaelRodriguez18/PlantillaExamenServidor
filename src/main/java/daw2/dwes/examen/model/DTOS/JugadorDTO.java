package daw2.dwes.examen.model.DTOS;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class JugadorDTO {

    @NotBlank(message = "Introduce el DNI.")
    @Size(min = 9, max = 9, message = "El DNI debe tener 9 caracteres.")
    private String dni;

    @NotBlank(message = "Introduce el nombre del jugador.")
    private String nombre;

    @NotNull(message = "Introduce el salario.")
    @DecimalMin(value = "0", message = "El salario debe ser mayor o igual que 0.")
    private double salario;

    @NotNull(message = "Introduce el dorsal.")
    @Min(value = 1, message = "El dorsal debe estar entre 1 y 99.")
    @Max(value = 99, message = "El dorsal debe estar entre 1 y 99.")
    private int dorsal;

    @NotNull(message = "Selecciona un equipo.")
    private Long equipoId;
}