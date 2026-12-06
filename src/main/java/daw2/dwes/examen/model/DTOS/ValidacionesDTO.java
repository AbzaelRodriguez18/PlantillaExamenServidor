package daw2.dwes.examen.model.DTOS;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

        import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ValidacionesDTO {

    /*
     * ============================================================
     * 1. RESTRICCIONES PARA STRING / TEXTOS
     * ============================================================
     */

    // @NotNull: no permite null. SÍ permite "" y "   ".
    @NotNull(message = "El campo no puede ser null.")
    private String ejemploNotNull;

    // @NotEmpty: no permite null ni vacío ("").
    // SÍ permite una cadena que solo tenga espacios ("   ").
    @NotEmpty(message = "El campo no puede estar vacío.")
    private String ejemploNotEmpty;

    // @NotBlank: no permite null, "" ni cadenas con solo espacios.
    // Es la más habitual para nombres, DNI, títulos, etc.
    @NotBlank(message = "El campo es obligatorio.")
    private String ejemploNotBlank;

    // @Size: limita la longitud. También sirve para listas, mapas y arrays.
    // No comprueba por sí sola que el valor no sea null.
    @Size(min = 2, max = 40, message = "Debe tener entre 2 y 40 caracteres.")
    private String ejemploSize;

    // @Pattern: obliga a cumplir una expresión regular (regex).
    // DNI español: 8 números y una letra. No comprueba que la letra sea la correcta.
    @Pattern(regexp = "^[0-9]{8}[A-Za-z]$",
            message = "El DNI debe tener 8 números y una letra.")
    private String ejemploPatternDni;

    // Teléfono: exactamente 9 dígitos.
    @Pattern(regexp = "^[0-9]{9}$",
            message = "El teléfono debe tener 9 números.")
    private String telefono;

    // @Email: comprueba que tenga formato de correo electrónico.
    // No comprueba que el correo exista realmente.
    @Email(message = "El correo no tiene un formato válido.")
    private String correo;

    /*
     * ============================================================
     * 2. RESTRICCIONES PARA NÚMEROS
     * ============================================================
     */

    // @Min / @Max: valor mínimo y máximo (normalmente para números enteros).
    @Min(value = 1, message = "El valor mínimo es 1.")
    @Max(value = 99, message = "El valor máximo es 99.")
    private Integer numero;

    // @DecimalMin / @DecimalMax: límites para números, incluidos decimales.
    // inclusive = false significa que el límite NO está permitido.
    @DecimalMin(value = "0.0", message = "Debe ser mayor o igual que 0.")
    @DecimalMax(value = "99999.99", message = "No puede superar 99999.99.")
    private BigDecimal precio;

    // @Positive: tiene que ser estrictamente mayor que 0.
    @Positive(message = "Debe ser mayor que 0.")
    private Integer cantidadPositiva;

    // @PositiveOrZero: tiene que ser mayor o igual que 0.
    @PositiveOrZero(message = "Debe ser mayor o igual que 0.")
    private BigDecimal salario;

    // @Negative: tiene que ser menor que 0.
    @Negative(message = "Debe ser menor que 0.")
    private Integer numeroNegativo;

    // @NegativeOrZero: tiene que ser menor o igual que 0.
    @NegativeOrZero(message = "Debe ser menor o igual que 0.")
    private Integer descuento;

    // @Digits: limita el número de cifras enteras y decimales.
    // Aquí: máximo 6 cifras antes de la coma y 2 después.
    @Digits(integer = 6, fraction = 2,
            message = "Debe tener como máximo 6 enteros y 2 decimales.")
    private BigDecimal importe;

    /*
     * NOTA SOBRE @NotNull:
     * No tiene sentido usar @NotNull con tipos primitivos (int, double,
     * boolean), porque nunca pueden valer null.
     *
     * Usa Integer, Double y Boolean si necesitas permitir/validar null.
     *
     * Para dinero, suele ser preferible BigDecimal en vez de double.
     */

    /*
     * ============================================================
     * 3. RESTRICCIONES PARA FECHAS
     * ============================================================
     */

    // @Past: la fecha debe estar en el pasado.
    @Past(message = "La fecha debe estar en el pasado.")
    private LocalDate fechaPasada;

    // @PastOrPresent: fecha pasada o de hoy.
    @PastOrPresent(message = "La fecha no puede ser futura.")
    private LocalDate fechaPasadaOPresente;

    // @Future: la fecha debe estar en el futuro.
    @Future(message = "La fecha debe estar en el futuro.")
    private LocalDate fechaFutura;

    // @FutureOrPresent: fecha futura o de hoy.
    @FutureOrPresent(message = "La fecha no puede estar en el pasado.")
    private LocalDate fechaFuturaOPresente;

    /*
     * ============================================================
     * 4. BOOLEANOS Y NULL
     * ============================================================
     */

    // @AssertTrue: el valor debe ser true.
    // Útil para aceptar condiciones o comprobar una casilla.
    @AssertTrue(message = "Debes aceptar las condiciones.")
    private Boolean aceptaCondiciones;

    // @AssertFalse: el valor debe ser false.
    @AssertFalse(message = "Este campo debe ser false.")
    private Boolean bloqueado;

    // @Null: el valor debe ser null.
    @Null(message = "Este campo debe ser null.")
    private String campoQueDebeSerNull;

    /*
     * ============================================================
     * 5. LISTAS, COLECCIONES Y ARRAYS
     * ============================================================
     */

    // @NotNull: la lista debe existir, pero podría estar vacía.
    @NotNull(message = "La lista no puede ser null.")
    private List<String> listaNoNull;

    // @NotEmpty: la lista no puede ser null ni estar vacía.
    @NotEmpty(message = "Debes introducir al menos un elemento.")
    private List<String> listaNoVacia;

    // @Size: número mínimo y máximo de elementos de la lista.
    @Size(min = 1, max = 5,
            message = "Debe haber entre 1 y 5 elementos.")
    private List<String> listaConLimite;

    // Validación de CADA elemento de la lista:
    // todos los nombres deben ser no nulos, no vacíos y no solo espacios.
    private List<@NotBlank String> nombres;

    /*
     * ============================================================
     * 6. VALIDAR OBJETOS DENTRO DE OTROS OBJETOS
     * ============================================================
     */

    // @Valid: activa también las validaciones del DTO anidado.
    // @NotNull: además obliga a que el objeto exista.
    @Valid
    @NotNull(message = "Los datos del equipo son obligatorios.")
    private EquipoDTO equipo;

    public static class EquipoDTO {
        @NotBlank(message = "El nombre del equipo es obligatorio.")
        private String nombre;
    }

    /*
     * ============================================================
     * 7. EJEMPLO COMPLETO: JUGADORDTO
     * ============================================================
     */

    public static class JugadorDTO {

        // No permite null, vacío ni solo espacios.
        @NotBlank(message = "Introduce el DNI.")
        // Exactamente 9 caracteres.
        @Size(min = 9, max = 9,
                message = "El DNI debe tener 9 caracteres.")
        // Opcional: 8 números y una letra.
        @Pattern(regexp = "^[0-9]{8}[A-Za-z]$",
                message = "El DNI debe tener 8 números y una letra.")
        private String dni;

        // Nombre obligatorio; no permite espacios como único contenido.
        @NotBlank(message = "Introduce el nombre del jugador.")
        private String nombre;

        // Double permite que el campo pueda ser null y @NotNull lo controle.
        @NotNull(message = "Introduce el salario.")
        @DecimalMin(value = "0.0",
                message = "El salario debe ser mayor o igual que 0.")
        private Double salario;

        // Integer permite que el campo pueda ser null.
        @NotNull(message = "Introduce el dorsal.")
        @Min(value = 1, message = "El dorsal debe estar entre 1 y 99.")
        @Max(value = 99, message = "El dorsal debe estar entre 1 y 99.")
        private Integer dorsal;

        // El identificador del equipo es obligatorio.
        @NotNull(message = "Selecciona un equipo.")
        private Long equipoId;
    }

    /*
     * ============================================================
     * 8. DIFERENCIA ENTRE @NotNull, @NotEmpty Y @NotBlank
     * ============================================================
     *
     * Valor       | @NotNull | @NotEmpty | @NotBlank
     * ------------|----------|-----------|----------
     * null        | ERROR    | ERROR     | ERROR
     * ""          | OK       | ERROR     | ERROR
     * "   "       | OK       | OK        | ERROR
     * "Juan"      | OK       | OK        | OK
     *
     * RESUMEN:
     * @NotNull  -> no puede ser null.
     * @NotEmpty -> no puede ser null ni estar vacío.
     * @NotBlank -> no puede ser null, vacío ni solo espacios.
     *
     * @NotEmpty se usa con String, colecciones, mapas y arrays.
     * @NotBlank se usa con textos (CharSequence).
     */

    /*
     * ============================================================
     * 9. EXPRESIONES REGULARES ÚTILES PARA @Pattern
     * ============================================================
     *
     * DNI (8 números + letra):
     * ^[0-9]{8}[A-Za-z]$
     *
     * Teléfono (9 números):
     * ^[0-9]{9}$
     *
     * Código postal (5 números):
     * ^[0-9]{5}$
     *
     * Solo letras y espacios (incluye vocales acentuadas y ñ):
     * ^[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ ]+$
     *
     * Usuario de 3 a 15 caracteres (letras, números y guion bajo):
     * ^[a-zA-Z0-9_]{3,15}$
     *
     * Contraseña de al menos 8 caracteres:
     * ^.{8,}$
     *
     * ^ = inicio del texto.
     * $ = final del texto.
     * [0-9] = un dígito.
     * {8} = exactamente 8 repeticiones.
     * {3,15} = entre 3 y 15 repeticiones.
     * + = una o más repeticiones.
     * * = cero o más repeticiones.
     */

    /*
     * ============================================================
     * 10. CÓMO ACTIVAR LAS VALIDACIONES EN EL CONTROLLER
     * ============================================================
     *
     * POST /jugadores
     *
     * @PostMapping
     * public ResponseEntity<?> crear(
     *         @Valid @RequestBody JugadorDTO dto) {
     *     return ResponseEntity.ok().build();
     * }
     *
     * IMPORTANTE:
     * - @Valid activa las restricciones del DTO recibido.
     * - @RequestBody convierte el JSON recibido en el DTO.
     * - Sin @Valid, las restricciones no se ejecutan automáticamente
     *   en ese parámetro del Controller.
     *
     * Para parámetros de ruta o query params también se puede usar
     * @Validated en el Controller (según el caso y la versión de Spring).
     *
     * Dependencia Maven habitual:
     *
     * <dependency>
     *     <groupId>org.springframework.boot</groupId>
     *     <artifactId>spring-boot-starter-validation</artifactId>
     * </dependency>
     */

    /*
     * ============================================================
     * 11. RESUMEN RÁPIDO PARA EL EXAMEN
     * ============================================================
     *
     * TEXTO:
     * @NotNull, @NotEmpty, @NotBlank, @Size, @Pattern, @Email
     *
     * NÚMEROS:
     * @Min, @Max, @DecimalMin, @DecimalMax, @Positive,
     * @PositiveOrZero, @Negative, @NegativeOrZero, @Digits
     *
     * FECHAS:
     * @Past, @PastOrPresent, @Future, @FutureOrPresent
     *
     * BOOLEANOS:
     * @AssertTrue, @AssertFalse
     *
     * NULL:
     * @Null, @NotNull
     *
     * LISTAS:
     * @NotNull, @NotEmpty, @Size, @Valid y restricciones en cada elemento
     *
     * OBJETOS ANIDADOS:
     * @Valid (y normalmente @NotNull si el objeto es obligatorio)
     *
     * RECUERDA:
     * - @NotNull en int/double/boolean primitivos no sirve para detectar null.
     * - Para campos obligatorios usa Integer/Double/Boolean si deben aceptar null.
     * - @Size limita longitud o cantidad, no el valor numérico.
     * - @Min/@Max limitan valores numéricos, no la longitud de un String.
     * - @Pattern valida el formato, no que el dato exista en la realidad.
     * - @Email valida formato aproximado, no existencia del correo.
     * - Las validaciones deben activarse, por ejemplo, con @Valid.
     */
}