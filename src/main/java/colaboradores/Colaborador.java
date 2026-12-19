package colaboradores;

import excepciones.DatoInvalidoException;
import excepciones.FechaInvalidaException;
import excepciones.Validador;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Colaborador de la empresa. Es pública para que la aplicación pueda usarla y
 * final porque no está pensada para tener subclases.
 */
public final class Colaborador extends Persona {

    // ===== ATRIBUTOS =====

    private static final int GRATIFICACION = 75000;
    private static final int COLACION = 20000;
    private static final int LOCOMOCION = 35000;
    private static final int PORCENTAJE_SALUD = 7;
    private static final int PORCENTAJE_AFP = 10;
    private static final int EDAD_MINIMA_INGRESO = 18;

    private final LocalDate fechaIngreso;
    private String cargo;
    private String departamento;
    private int sueldoBase;
    private boolean activo;

    // ===== CONSTRUCTORES =====

    /**
     * Crea un colaborador validando sus datos personales, laborales y sueldo.
     *
     * @param rut RUT sin formato
     * @param nombre nombre
     * @param apellidoPaterno apellido paterno
     * @param apellidoMaterno apellido materno
     * @param genero género
     * @param fechaNacimiento fecha de nacimiento
     * @param fechaIngreso fecha de ingreso a la empresa
     * @param cargo cargo
     * @param departamento departamento
     * @param sueldoBase sueldo base
     * @throws DatoInvalidoException si un dato de texto o sueldo no es válido
     * @throws FechaInvalidaException si una fecha es inválida o no cumple la edad mínima
     */
    public Colaborador(String rut, String nombre, String apellidoPaterno, String apellidoMaterno,
                       Genero genero, LocalDate fechaNacimiento, LocalDate fechaIngreso,
                       String cargo, String departamento, int sueldoBase) {
        super(rut, nombre, apellidoPaterno, apellidoMaterno, genero, fechaNacimiento);
        if (fechaIngreso == null) {
            throw new FechaInvalidaException("La fecha de ingreso es obligatoria.");
        }
        if (fechaIngreso.isAfter(LocalDate.now())) {
            throw new FechaInvalidaException("La fecha de ingreso no puede ser futura.");
        }
        if (getFechaNacimiento().plusYears(EDAD_MINIMA_INGRESO).isAfter(fechaIngreso)) {
            throw new FechaInvalidaException(
                    "El colaborador debe tener al menos 18 años a la fecha de ingreso.");
        }
        this.fechaIngreso = fechaIngreso;
        this.cargo = Validador.validarTextoAlfanumerico(cargo, "cargo");
        this.departamento = Validador.validarTextoAlfanumerico(departamento, "departamento");
        Validador.validarPositivo(sueldoBase, "sueldo base");
        this.sueldoBase = sueldoBase;
        this.activo = true;
    }

    // ===== MÉTODOS =====

    /**
     * Obtiene la fecha de ingreso.
     *
     * @return fecha de ingreso
     */
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     * Obtiene el cargo.
     *
     * @return cargo
     */
    public String getCargo() {
        return cargo;
    }

    /**
     * Actualiza el cargo.
     *
     * @param cargo nuevo cargo
     * @throws DatoInvalidoException si el cargo no es válido
     */
    public void setCargo(String cargo) {
        this.cargo = Validador.validarTextoAlfanumerico(cargo, "cargo");
    }

    /**
     * Obtiene el departamento.
     *
     * @return departamento
     */
    public String getDepartamento() {
        return departamento;
    }

    /**
     * Actualiza el departamento.
     *
     * @param departamento nuevo departamento
     * @throws DatoInvalidoException si el departamento no es válido
     */
    public void setDepartamento(String departamento) {
        this.departamento = Validador.validarTextoAlfanumerico(departamento, "departamento");
    }

    /**
     * Obtiene el sueldo base.
     *
     * @return sueldo base
     */
    public int getSueldoBase() {
        return sueldoBase;
    }

    /**
     * Actualiza el sueldo base.
     *
     * @param sueldoBase nuevo sueldo base
     * @throws DatoInvalidoException si el sueldo base no es positivo
     */
    public void setSueldoBase(int sueldoBase) {
        Validador.validarPositivo(sueldoBase, "sueldo base");
        this.sueldoBase = sueldoBase;
    }

    /**
     * Indica si el colaborador está activo.
     *
     * @return true si está activo
     */
    public boolean getActivo() {
        return activo;
    }

    /**
     * Calcula el sueldo imponible sumando el sueldo base y la gratificación.
     *
     * @return monto imponible
     */
    public long calcularImponible() {
        return (long) sueldoBase + GRATIFICACION;
    }

    /**
     * Calcula el descuento de salud sobre el imponible.
     *
     * @return descuento de salud
     */
    public long calcularDescuentoSalud() {
        long imponible = calcularImponible();
        // Math.round evita el error lógico de truncar los porcentajes.
        return Math.round(imponible * PORCENTAJE_SALUD / 100.0);
    }

    /**
     * Calcula el descuento de AFP sobre el imponible.
     *
     * @return descuento de AFP
     */
    public long calcularDescuentoAfp() {
        long imponible = calcularImponible();
        // Math.round evita el error lógico de truncar los porcentajes.
        return Math.round(imponible * PORCENTAJE_AFP / 100.0);
    }

    /**
     * Calcula el sueldo líquido sumando haberes no imponibles y restando
     * salud y AFP del imponible.
     *
     * @return sueldo líquido
     */
    public long calcularSueldoLiquido() {
        // Salud y AFP se descuentan del imponible; colación y locomoción son haberes no imponibles y se suman sin descuentos, como en una liquidación real.
        return calcularImponible() + COLACION + LOCOMOCION
                - calcularDescuentoSalud() - calcularDescuentoAfp();
    }

    /**
     * Calcula los días transcurridos desde el ingreso.
     *
     * @return días en el cargo
     */
    public long getDiasEnCargo() {
        return ChronoUnit.DAYS.between(fechaIngreso, LocalDate.now());
    }

    /**
     * Desactiva al colaborador.
     *
     * @throws ColaboradorInactivoException si ya estaba inactivo
     */
    public void desactivar() {
        if (!activo) {
            throw new ColaboradorInactivoException(
                    "El colaborador " + getNombre() + " ya está inactivo.");
        }
        activo = false;
    }

    /**
     * Resume al colaborador en el formato del listado de la empresa.
     *
     * @return nombre, edad y cargo
     */
    @Override
    public String getResumen() {
        return getNombre() + ", " + getEdad() + ", " + cargo;
    }

    /**
     * Genera la ficha completa del colaborador.
     *
     * @return ficha con datos personales, laborales y sueldo
     */
    public String getFicha() {
        return "RUT: " + getRutFormateado()
                + "\nNombre: " + getNombreCompleto()
                + "\nEdad: " + getEdad() + " años"
                + "\nGénero: " + getGenero().getDescripcion()
                + "\nCargo: " + getDiasEnCargo() + " días - " + cargo
                + "\nDepartamento: " + departamento
                + "\nSueldo líquido: $" + Validador.formatearMonto(calcularSueldoLiquido())
                + " [Base $" + Validador.formatearMonto(sueldoBase)
                + ", Gratificación $" + Validador.formatearMonto(GRATIFICACION)
                + ", Colación $" + Validador.formatearMonto(COLACION)
                + ", Locomoción $" + Validador.formatearMonto(LOCOMOCION)
                + ", Salud -$" + Validador.formatearMonto(calcularDescuentoSalud())
                + ", AFP -$" + Validador.formatearMonto(calcularDescuentoAfp()) + "]"
                + "\nEstado: " + (activo ? "Activo" : "Inactivo");
    }
}
