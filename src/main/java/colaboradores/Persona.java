package colaboradores;

import excepciones.DatoInvalidoException;
import excepciones.FechaInvalidaException;
import excepciones.Validador;
import java.time.LocalDate;
import java.time.Period;

/**
 * Clase abstracta porque en el sistema no existen "personas" sueltas, solo
 * tipos concretos como Colaborador; agrupa los datos comunes a cualquier persona.
 */
public abstract class Persona {

    // ===== ATRIBUTOS =====

    private final String rut;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private Genero genero;
    private final LocalDate fechaNacimiento;

    // ===== CONSTRUCTORES =====

    /**
     * Crea una persona y valida sus datos comunes.
     *
     * @param rut RUT sin formato
     * @param nombre nombres de la persona
     * @param apellidoPaterno apellido paterno
     * @param apellidoMaterno apellido materno
     * @param genero género
     * @param fechaNacimiento fecha de nacimiento
     * @throws DatoInvalidoException si algún dato de texto o género no es válido
     * @throws FechaInvalidaException si la fecha es nula o futura
     */
    protected Persona(String rut, String nombre, String apellidoPaterno, String apellidoMaterno,
                      Genero genero, LocalDate fechaNacimiento) {
        this.rut = Validador.validarRut(rut);
        this.nombre = Validador.validarSoloLetras(nombre, "nombre");
        this.apellidoPaterno = Validador.validarSoloLetras(apellidoPaterno, "apellido paterno");
        this.apellidoMaterno = Validador.validarSoloLetras(apellidoMaterno, "apellido materno");
        if (genero == null) {
            throw new DatoInvalidoException("El género es obligatorio.");
        }
        this.genero = genero;
        if (fechaNacimiento == null) {
            throw new FechaInvalidaException("La fecha de nacimiento es obligatoria.");
        }
        if (fechaNacimiento.isAfter(LocalDate.now())) {
            throw new FechaInvalidaException("La fecha de nacimiento no puede ser futura.");
        }
        this.fechaNacimiento = fechaNacimiento;
    }

    // ===== MÉTODOS =====

    /**
     * Obtiene el RUT normalizado.
     *
     * @return RUT sin formato
     */
    public String getRut() {
        return rut;
    }

    /**
     * Obtiene el nombre.
     *
     * @return nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Actualiza el nombre.
     *
     * @param nombre nuevo nombre
     * @throws DatoInvalidoException si el nombre no es válido
     */
    public void setNombre(String nombre) {
        this.nombre = Validador.validarSoloLetras(nombre, "nombre");
    }

    /**
     * Obtiene el apellido paterno.
     *
     * @return apellido paterno
     */
    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    /**
     * Actualiza el apellido paterno.
     *
     * @param apellidoPaterno nuevo apellido paterno
     * @throws DatoInvalidoException si el apellido no es válido
     */
    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = Validador.validarSoloLetras(apellidoPaterno, "apellido paterno");
    }

    /**
     * Obtiene el apellido materno.
     *
     * @return apellido materno
     */
    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    /**
     * Actualiza el apellido materno.
     *
     * @param apellidoMaterno nuevo apellido materno
     * @throws DatoInvalidoException si el apellido no es válido
     */
    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = Validador.validarSoloLetras(apellidoMaterno, "apellido materno");
    }

    /**
     * Obtiene el género.
     *
     * @return género
     */
    public Genero getGenero() {
        return genero;
    }

    /**
     * Actualiza el género.
     *
     * @param genero nuevo género
     * @throws DatoInvalidoException si el género es nulo
     */
    public void setGenero(Genero genero) {
        if (genero == null) {
            throw new DatoInvalidoException("El género es obligatorio.");
        }
        this.genero = genero;
    }

    /**
     * Obtiene la fecha de nacimiento.
     *
     * @return fecha de nacimiento
     */
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * Obtiene el RUT formateado.
     *
     * @return RUT con puntos y guion
     */
    public String getRutFormateado() {
        return Validador.formatearRut(rut);
    }

    /**
     * Obtiene el nombre completo en el orden indicado por la consigna.
     *
     * @return nombre y apellidos
     */
    public String getNombreCompleto() {
        // Orden de los apellidos según la consigna del examen: Nombre, Apellido_M, Apellido_P. Se sigue literalmente aunque en Chile el orden habitual sea paterno y luego materno.
        return nombre + ", " + apellidoMaterno + ", " + apellidoPaterno;
    }

    /**
     * Calcula la edad actual.
     *
     * @return edad en años
     */
    public int getEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    /**
     * Resume la persona en una línea.
     *
     * @return resumen de la persona
     */
    public abstract String getResumen();
}
