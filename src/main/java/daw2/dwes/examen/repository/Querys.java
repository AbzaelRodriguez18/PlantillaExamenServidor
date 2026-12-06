package daw2.dwes.examen.repository;



import daw2.dwes.examen.model.Equipo;
import daw2.dwes.examen.model.Jugador;// Buscar por nombre exacto
import jakarta.transaction.Transactional;
import org.hibernate.query.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

public interface Querys extends JpaRepository<Jugador, String> {

    List<Jugador> findByNombre(String nombre);

    // Buscar por DNI
    Optional<Jugador> findByDni(String dni);

    // Buscar por salario
    List<Jugador> findBySalario(Double salario);

    // Buscar por dorsal
    List<Jugador> findByDorsal(Integer dorsal);


    /*
     * =====================================================
     * 2. BUSQUEDAS DE TEXTO
     * =====================================================
     */

    // Contiene un texto
    List<Jugador> findByNombreContaining(String nombre);

    // Contiene ignorando mayúsculas
    List<Jugador> findByNombreContainingIgnoreCase(String nombre);

    // Empieza por
    List<Jugador> findByNombreStartingWith(String nombre);

    // Termina por
    List<Jugador> findByNombreEndingWith(String nombre);

    // Ignorar mayúsculas
    List<Jugador> findByNombreIgnoreCase(String nombre);


    /*
     * =====================================================
     * 3. OPERADORES AND / OR
     * =====================================================
     */

    // Las dos condiciones deben cumplirse
    List<Jugador> findByNombreAndDorsal(
            String nombre, Integer dorsal
    );

    // Basta con que se cumpla una
    List<Jugador> findByNombreOrDorsal(
            String nombre, Integer dorsal
    );

    // Tres condiciones
    List<Jugador> findByNombreAndDorsalAndSalario(
            String nombre, Integer dorsal, Double salario
    );


    /*
     * =====================================================
     * 4. OPERADORES NUMERICOS
     * =====================================================
     */

    // Mayor que >
    List<Jugador> findBySalarioGreaterThan(Double salario);

    // Mayor o igual >=
    List<Jugador> findBySalarioGreaterThanEqual(Double salario);

    // Menor que <
    List<Jugador> findBySalarioLessThan(Double salario);

    // Menor o igual <=
    List<Jugador> findBySalarioLessThanEqual(Double salario);

    // Entre dos valores
    List<Jugador> findBySalarioBetween(Double min, Double max);

    // Distinto de
    List<Jugador> findBySalarioNot(Double salario);

    // Dentro de una lista
    List<Jugador> findByDorsalIn(List<Integer> dorsales);


    /*
     * =====================================================
     * 5. VALORES NULL
     * =====================================================
     */

    // Es null
    List<Jugador> findByEquipoIsNull();

    // No es null
    List<Jugador> findByEquipoIsNotNull();


    /*
     * =====================================================
     * 6. ORDENAR RESULTADOS
     * =====================================================
     */

    // Orden ascendente
    List<Jugador> findAllByOrderByNombreAsc();

    // Orden descendente
    List<Jugador> findAllByOrderBySalarioDesc();

    // Dos criterios de ordenación
    List<Jugador> findAllByOrderBySalarioDescDorsalAsc();


    /*
     * =====================================================
     * 7. LIMITAR RESULTADOS
     * =====================================================
     */

    // Primer resultado
    Optional<Jugador> findFirstByOrderBySalarioDesc();

    // Los 3 mejores salarios
    List<Jugador> findTop3ByOrderBySalarioDesc();

    // Los 5 dorsales menores
    List<Jugador> findTop5ByOrderByDorsalAsc();


    /*
     * =====================================================
     * 8. CONTAR, EXISTENCIA Y ELIMINAR
     * =====================================================
     */

    // Contar jugadores por nombre
    long countByNombre(String nombre);

    // Comprobar si existe un DNI
    boolean existsByDni(String dni);

    // Contar jugadores de un equipo
    long countByEquipo_Id(Long equipoId);

    // Eliminar por DNI
    void deleteByDni(String dni);

    // Eliminar por equipo
    void deleteByEquipo_Id(Long equipoId);


    /*
     * =====================================================
     * 9. BUSQUEDAS POR RELACIONES
     * =====================================================
     *
     * Jugador tiene:
     * private Equipo equipo;
     *
     * Equipo tiene:
     * private Long id;
     * private String nombre;
     * private String liga;
     */

    // Buscar jugadores por ID del equipo
    List<Jugador> findByEquipo_Id(Long equipoId);

    // Buscar jugadores por nombre del equipo
    List<Jugador> findByEquipo_Nombre(String nombre);

    // Buscar jugadores por liga del equipo
    List<Jugador> findByEquipo_Liga(String liga);

    // Equipo y salario
    List<Jugador> findByEquipo_IdAndSalarioGreaterThan(
            Long equipoId, Double salario
    );

    // Equipos que tienen jugadores
    List<Equipo> findByJugadoresIsNotEmpty();


    /*
     * =====================================================
     * 10. @QUERY - JPQL
     * =====================================================
     *
     * IMPORTANTE:
     * JPQL utiliza nombres de ENTIDADES y ATRIBUTOS JAVA.
     * No utiliza nombres de tablas ni columnas SQL.
     */

    @Query("SELECT j FROM Jugador j WHERE j.nombre = :nombre")
    List<Jugador> buscarPorNombre(
            @Param("nombre") String nombre
    );

    // AND
    @Query("""
    SELECT j FROM Jugador j
    WHERE j.salario > :salario
    AND j.dorsal < :dorsal
""")
    List<Jugador> buscarPorSalarioYDorsal(
            @Param("salario") Double salario,
            @Param("dorsal") Integer dorsal
    );

    // OR
    @Query("""
    SELECT j FROM Jugador j
    WHERE j.nombre = :nombre
    OR j.dorsal = :dorsal
""")
    List<Jugador> buscarPorNombreODorsal(
            @Param("nombre") String nombre,
            @Param("dorsal") Integer dorsal
    );

    // LIKE: contiene texto
    @Query("""
    SELECT j FROM Jugador j
    WHERE j.nombre LIKE %:nombre%
""")
    List<Jugador> buscarNombreParcial(
            @Param("nombre") String nombre
    );

    // BETWEEN
    @Query("""
    SELECT j FROM Jugador j
    WHERE j.salario BETWEEN :min AND :max
""")
    List<Jugador> buscarEntreSalarios(
            @Param("min") Double min,
            @Param("max") Double max
    );

    // ORDER BY
    @Query("""
    SELECT j FROM Jugador j
    ORDER BY j.salario DESC
""")
    List<Jugador> ordenarSalarios();


    /*
     * =====================================================
     * 11. JOIN ENTRE ENTIDADES
     * =====================================================
     */

    // Jugadores de un equipo
    @Query("""
    SELECT j FROM Jugador j
    JOIN j.equipo e
    WHERE e.nombre = :nombre
""")
    List<Jugador> buscarPorEquipo(
            @Param("nombre") String nombre
    );

    // Jugadores de una liga
    @Query("""
    SELECT j FROM Jugador j
    JOIN j.equipo e
    WHERE e.liga = :liga
""")
    List<Jugador> buscarPorLiga(
            @Param("liga") String liga
    );

    // LEFT JOIN: incluye equipos sin jugadores
    @Query("""
    SELECT e FROM Equipo e
    LEFT JOIN e.jugadores j
""")
    List<Equipo> buscarTodosLosEquipos();

    // JOIN FETCH: recuperar también la relación
    @Query("""
    SELECT j FROM Jugador j
    JOIN FETCH j.equipo
    WHERE j.dni = :dni
""")
    Optional<Jugador> buscarConEquipo(
            @Param("dni") String dni
    );


    /*
     * =====================================================
     * 12. SQL NATIVO
     * =====================================================
     *
     * nativeQuery = true permite escribir SQL tradicional.
     */

    @Query(
            value = "SELECT * FROM jugador WHERE salario > :salario",
            nativeQuery = true
    )
    List<Jugador> buscarPorSalarioSQL(
            @Param("salario") Double salario
    );


    /*
     * =====================================================
     * 13. UPDATE Y DELETE PERSONALIZADOS
     * =====================================================
     *
     * @Modifying = indica que modifica datos.
     * @Transactional = ejecuta dentro de una transacción.
     */

    @Modifying
    @Transactional
    @Query("""
    UPDATE Jugador j
    SET j.salario = :salario
    WHERE j.dni = :dni
""")
    int actualizarSalario(
            @Param("dni") String dni,
            @Param("salario") Double salario
    );

    @Modifying
    @Transactional
    @Query("""
    DELETE FROM Jugador j
    WHERE j.dni = :dni
""")
    int eliminarPorDni(@Param("dni") String dni);




    /*
     * =====================================================
     * 15. TABLA RAPIDA DE OPERADORES
     * =====================================================
     *
     * Igual                  -> findByNombre
     * Distinto               -> findByNombreNot
     * Mayor                  -> GreaterThan
     * Mayor o igual          -> GreaterThanEqual
     * Menor                  -> LessThan
     * Menor o igual          -> LessThanEqual
     * Entre                  -> Between
     * Contiene               -> Containing
     * Empieza                -> StartingWith
     * Termina                -> EndingWith
     * Ignorar mayúsculas     -> IgnoreCase
     * Y                      -> And
     * O                      -> Or
     * Nulo                   -> IsNull
     * No nulo                -> IsNotNull
     * En una lista           -> In
     * Orden ascendente       -> Asc
     * Orden descendente      -> Desc
     * Limitar                -> Top / First
     * Contar                 -> countBy
     * Existe                 -> existsBy
     * Eliminar               -> deleteBy
     *
     * =====================================================
     * 16. IMPORTACIONES HABITUALES
     * =====================================================
     *
     * import org.springframework.data.jpa.repository.JpaRepository;
     * import org.springframework.data.jpa.repository.Query;
     * import org.springframework.data.repository.query.Param;
     * import org.springframework.data.jpa.repository.Modifying;
     * import org.springframework.data.domain.Page;
     * import org.springframework.data.domain.Pageable;
     * import org.springframework.data.domain.PageRequest;
     * import org.springframework.data.domain.Sort;
     * import org.springframework.transaction.annotation.Transactional;
     * import java.util.List;
     * import java.util.Optional;
     */
}