package app;

import colaboradores.Colaborador;
import colaboradores.ColaboradorInactivoException;
import colaboradores.Genero;
import excepciones.DatoInvalidoException;
import excepciones.RutInvalidoException;
import excepciones.Validador;
import java.time.LocalDate;
import java.time.Period;

/**
 * Demuestra cuatro tipos de problemas que pueden ocurrir en el sistema.
 *
 * <p>Un error sintáctico viola las reglas de escritura de Java. El compilador
 * lo detecta y el programa no se ejecuta; por ejemplo, olvidar un punto y coma.
 * Un error de tipos (semántico) tiene escritura correcta, pero el tipo del valor
 * no corresponde al de la variable; también lo detecta el compilador, como
 * {@code int sueldoBase = "500000";}.
 *
 * <p>Un error lógico permite compilar y ejecutar el programa, pero produce un
 * resultado incorrecto porque una regla está mal escrita. Java no lo detecta;
 * por ejemplo, descontar salud y AFP del total con bonos en vez del imponible.
 *
 * <p>Una excepción (error de ejecución) ocurre durante la ejecución cuando
 * una operación no se puede realizar, como convertir {@code "abc"} a número,
 * usar una fecha inexistente o validar un RUT inválido. Si no se controla con
 * {@code try/catch}, el programa se detiene abruptamente. Una {@code Exception}
 * es un objeto que se puede capturar y manejar, a diferencia de los errores
 * sintácticos, de tipos y lógicos; por eso el sistema puede recuperarse y volver
 * a pedir el dato.
 */
public final class DemostracionErrores {

    // ===== EJEMPLOS DE ERRORES SINTÁCTICOS =====
    // Incorrecto: int sueldoBase = 500000
    // Mensaje aproximado: ';' expected
    // Correcto:   int sueldoBase = 500000;
    //
    // Incorrecto: System.out.println("Sueldo: " + sueldoBase;
    // Mensaje aproximado: ')' expected
    // Correcto:   System.out.println("Sueldo: " + sueldoBase);
    //
    // Incorrecto: if (sueldoBase > 0) { System.out.println("Válido");
    // Mensaje aproximado: reached end of file while parsing
    // Correcto:   if (sueldoBase > 0) { System.out.println("Válido"); }
    //
    // ===== EJEMPLOS DE ERRORES DE TIPOS (SEMÁNTICOS) =====
    // Incorrecto: int sueldoBase = "500000";
    // Mensaje: incompatible types
    // Correcto:   int sueldoBase = 500000;
    //
    // Incorrecto: String rut = 123456785;
    // Mensaje: incompatible types
    // Correcto:   String rut = "123456785";

    // ===== CONSTRUCTORES =====

    private DemostracionErrores() {
    }

    // ===== MÉTODOS =====

    /**
     * Compara cálculos correctos con cálculos que contienen errores lógicos.
     */
    public static void demostrarErroresLogicos() {
        System.out.println("Descuentos calculados sobre el total con bonos (incorrecto):");
        long liquidoIncorrecto = calcularLiquidoConDescuentoSobreTotal(500000);
        System.out.println("Líquido: $" + Validador.formatearMonto(liquidoIncorrecto));

        System.out.println("Descuentos calculados sobre el imponible (correcto):");
        long liquidoCorrecto = calcularLiquidoCorrecto(500000);
        System.out.println("Líquido: $" + Validador.formatearMonto(liquidoCorrecto));
        Colaborador colaborador = crearColaboradorPrueba(500000);
        System.out.println("Sueldo líquido de Colaborador: $"
                + Validador.formatearMonto(colaborador.calcularSueldoLiquido()));

        System.out.println("Para imponible 75001, ambos métodos parecen dar el mismo valor:");
        System.out.println("Salud: truncado "
                + calcularDescuentoTruncado(75001, 7) + ", redondeado "
                + calcularDescuentoRedondeado(75001, 7));
        System.out.println("AFP: truncado "
                + calcularDescuentoTruncado(75001, 10) + ", redondeado "
                + calcularDescuentoRedondeado(75001, 10));

        System.out.println("Para imponible 75050, se observa la diferencia en salud:");
        long descuentoTruncado = calcularDescuentoTruncado(75050, 7);
        long descuentoRedondeado = calcularDescuentoRedondeado(75050, 7);
        System.out.println("Truncado: " + descuentoTruncado);
        System.out.println("Redondeado: " + descuentoRedondeado);

        LocalDate nacimiento = LocalDate.now().plusDays(1).minusYears(30);
        int edadIncorrecta = calcularEdadSoloConAnio(nacimiento);
        int edadCorrecta = calcularEdadConPeriodo(nacimiento);
        System.out.println("Edad restando solo años (incorrecto): " + edadIncorrecta);
        System.out.println("Edad con Period.between (correcto): " + edadCorrecta);
    }

    /**
     * Demuestra excepciones del sistema, de validación y de negocio controladas.
     */
    public static void demostrarExcepcionVsError() {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        }
        System.out.println("El programa continúa");

        try {
            Validador.validarRut("123456789");
        } catch (RutInvalidoException e) {
            System.out.println("RutInvalidoException: " + e.getMessage());
        }
        System.out.println("El programa continúa");

        try {
            Colaborador colaborador = crearColaboradorPrueba(500000);
            colaborador.desactivar();
            colaborador.desactivar();
        } catch (ColaboradorInactivoException e) {
            System.out.println("ColaboradorInactivoException: " + e.getMessage());
        }
        System.out.println("El programa continúa");
    }

    /**
     * Compara la captura de una excepción específica con la captura genérica.
     */
    public static void compararCapturaGenericaYEspecifica() {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Captura específica: " + e.getClass().getSimpleName());
        }
        try {
            Integer.parseInt("abc");
        // Solo con fines demostrativos: en el menú no se usa catch (Exception e).
        } catch (Exception e) {
            System.out.println("Captura genérica: " + e.getClass().getSimpleName());
        }

        try {
            String texto = null;
            texto.length();
        // Solo con fines demostrativos: en el menú no se usa catch (Exception e).
        } catch (Exception e) {
            System.out.println("La captura genérica también atrapó: "
                    + e.getClass().getSimpleName());
        }
        System.out.println("La captura específica identifica el problema esperado.");
        System.out.println("La captura genérica puede ocultar errores de programación.");
    }

    /**
     * Muestra que finally se ejecuta tanto con error como sin error.
     */
    public static void demostrarOrdenTryCatchFinally() {
        try {
            System.out.println("try: inicio");
        } catch (DatoInvalidoException e) {
            System.out.println("catch: " + e.getMessage());
        } finally {
            System.out.println("finally: siempre se ejecuta");
        }

        try {
            System.out.println("try: inicio");
            throw new DatoInvalidoException("Dato inválido de demostración.");
        } catch (DatoInvalidoException e) {
            System.out.println("catch: " + e.getMessage());
        } finally {
            System.out.println("finally: siempre se ejecuta");
        }
    }

    private static long calcularLiquidoConDescuentoSobreTotal(int sueldoBase) {
        final int gratificacion = 75000;
        final int colacion = 20000;
        final int locomocion = 35000;
        long totalConBonos = (long) sueldoBase + gratificacion + colacion + locomocion;
        long salud = Math.round(totalConBonos * 0.07);
        long afp = Math.round(totalConBonos * 0.10);
        // El compilador no detecta que la regla de negocio usa una base incorrecta.
        return totalConBonos - salud - afp;
    }

    private static long calcularLiquidoCorrecto(int sueldoBase) {
        final int gratificacion = 75000;
        final int colacion = 20000;
        final int locomocion = 35000;
        long imponible = (long) sueldoBase + gratificacion;
        long salud = Math.round(imponible * 0.07);
        long afp = Math.round(imponible * 0.10);
        return imponible + colacion + locomocion - salud - afp;
    }

    private static long calcularDescuentoTruncado(long imponible, int porcentaje) {
        // El compilador acepta la división entera, aunque trunque los decimales.
        return imponible * porcentaje / 100;
    }

    private static long calcularDescuentoRedondeado(long imponible, int porcentaje) {
        return Math.round(imponible * porcentaje / 100.0);
    }

    private static int calcularEdadSoloConAnio(LocalDate fechaNacimiento) {
        // El compilador no conoce la regla del cumpleaños pendiente del año actual.
        return LocalDate.now().getYear() - fechaNacimiento.getYear();
    }

    private static int calcularEdadConPeriodo(LocalDate fechaNacimiento) {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    private static Colaborador crearColaboradorPrueba(int sueldoBase) {
        return new Colaborador("123456785", "Juan", "Pérez", "Soto",
                Genero.MASCULINO, LocalDate.of(1990, 3, 15),
                LocalDate.of(2020, 3, 1), "Analista", "Tecnología", sueldoBase);
    }
}
