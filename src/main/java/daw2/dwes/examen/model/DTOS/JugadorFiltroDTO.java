package daw2.dwes.examen.model.DTOS;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JugadorFiltroDTO {

    private String busqueda = "";

    public String getBusqueda() {
        return busqueda.strip();
    }
}
