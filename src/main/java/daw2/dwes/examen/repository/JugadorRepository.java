package daw2.dwes.examen.repository;

import daw2.dwes.examen.model.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface JugadorRepository extends JpaRepository<Jugador, String> {
 @Query("""
            SELECT p FROM Jugador p
            WHERE LOWER(p.nombre) LIKE CONCAT(LOWER(:busqueda), '%')
            OR LOWER(p.equipo.nombre) LIKE CONCAT(LOWER(:busqueda), '%')
            ORDER BY p.nombre
          """)
    List<Jugador> encontrarpornombreoequipo(@Param("busqueda") String busqueda);

}