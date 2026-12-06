package daw2.dwes.examen.model.DTOS;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class EquipoDTO {

    private Long id;

    @NotBlank(message = "Introduce el nombre del equipo.")
    private String nombre;

    @NotNull(message = "Introduce la fecha de fundación.")
    @PastOrPresent(message = "La fecha de fundación no puede ser futura.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaFundacion;

    @NotNull(message = "Selecciona una liga.")
    private String liga;

}



