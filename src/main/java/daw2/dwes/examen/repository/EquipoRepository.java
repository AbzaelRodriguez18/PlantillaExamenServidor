package daw2.dwes.examen.repository;

import daw2.dwes.examen.model.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EquipoRepository extends JpaRepository<Equipo, Long> {
    @Query("select equipo from Equipo equipo order by equipo.nombre")
    List<Equipo> encontraratodospornombreAscendente();


}