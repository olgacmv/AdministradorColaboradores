package app;

import colaboradores.Colaborador;
import colaboradores.ColaboradorInactivoException;
import colaboradores.Genero;
import colaboradores.Persona;
import excepciones.DatoInvalidoException;
import excepciones.FechaInvalidaException;
import excepciones.RutInvalidoException;
import excepciones.Validador;
import java.time.LocalDate;

/**
 * Ejecuta casos de demostración de la librería de validación.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        casosLibreria();
        casosColaborador();
    }

    private static void casosLibreria() {
        System.out.println("--- Caso 1: fecha válida ---");
        System.out.println(Validador.formatearFecha(Validador.parsearFecha("15-03-1990")));

        System.out.println("--- Caso 2: fecha inexistente ---");
        try {
            Validador.parsearFecha("31-02-2026");
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 3: fecha con formato incorrecto ---");
        try {
            Validador.parsearFecha("15/03/1990");
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 4: RUT de ocho dígitos ---");
        System.out.println(Validador.formatearRut(Validador.validarRut("123456785")));

        System.out.println("--- Caso 5: RUT de siete dígitos ---");
        System.out.println(Validador.formatearRut(Validador.validarRut("12345674")));

        System.out.println("--- Caso 6: RUT con K minúscula ---");
        System.out.println(Validador.formatearRut(Validador.validarRut("15000005k")));

        System.out.println("--- Caso 7: dígito verificador incorrecto ---");
        try {
            Validador.validarRut("123456789");
        } catch (RutInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 8: RUT con puntos y guion ---");
        try {
            Validador.validarRut("12.345.678-5");
        } catch (RutInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 9: RUT con letra en el cuerpo ---");
        try {
            Validador.validarRut("12a456785");
        } catch (RutInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 10: texto alfanumérico con espacios repetidos ---");
        System.out.println(Validador.validarTextoAlfanumerico("Analista   de   Datos 2", "cargo"));

        System.out.println("--- Caso 11: respuestas S o N ---");
        System.out.println(Validador.parsearSiNo("s"));
        try {
            Validador.parsearSiNo("quizás");
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 12: entero que supera el máximo ---");
        try {
            Validador.parsearEntero("9999999999", "sueldo base");
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 13: RUT que comienza con cero ---");
        try {
            Validador.validarRut("000000000");
        } catch (RutInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }

    private static void casosColaborador() {
        System.out.println("--- Caso 14: ficha de colaborador válido ---");
        Colaborador colaborador = new Colaborador(
                "123456785", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                LocalDate.of(1990, 3, 15), LocalDate.of(2020, 3, 1),
                "Analista de Datos", "Tecnología", 500000);
        System.out.println(colaborador.getFicha());

        System.out.println("--- Caso 15: resumen polimórfico ---");
        Persona persona = colaborador;
        System.out.println(persona.getResumen());

        System.out.println("--- Caso 16: opción de género ---");
        System.out.println(Genero.desdeOpcion(2));
        try {
            Genero.desdeOpcion(4);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 17: menor de 18 años al ingreso ---");
        try {
            new Colaborador("123456785", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                    LocalDate.of(2003, 6, 10), LocalDate.of(2021, 6, 1),
                    "Analista", "Tecnología", 500000);
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 18: cumple 18 años el día del ingreso ---");
        Colaborador limiteEdad = new Colaborador(
                "123456785", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                LocalDate.of(2003, 6, 1), LocalDate.of(2021, 6, 1),
                "Analista", "Tecnología", 500000);
        System.out.println(limiteEdad.getResumen());

        System.out.println("--- Caso 19: fecha de ingreso futura ---");
        try {
            new Colaborador("123456785", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                    LocalDate.of(1990, 3, 15), LocalDate.now().plusDays(1),
                    "Analista", "Tecnología", 500000);
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 20: sueldo base cero ---");
        try {
            new Colaborador("123456785", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                    LocalDate.of(1990, 3, 15), LocalDate.of(2020, 3, 1),
                    "Analista", "Tecnología", 0);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 21: RUT inválido ---");
        try {
            new Colaborador("123456789", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                    LocalDate.of(1990, 3, 15), LocalDate.of(2020, 3, 1),
                    "Analista", "Tecnología", 500000);
        } catch (RutInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 22: nombre con números ---");
        try {
            new Colaborador("123456785", "Juan2", "Pérez", "Soto", Genero.MASCULINO,
                    LocalDate.of(1990, 3, 15), LocalDate.of(2020, 3, 1),
                    "Analista", "Tecnología", 500000);
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 23: desactivar colaborador ---");
        colaborador.desactivar();
        System.out.println(colaborador.getActivo() ? "Activo" : "Inactivo");
        try {
            colaborador.desactivar();
        } catch (ColaboradorInactivoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 24: redondeo en el cálculo de sueldo ---");
        Colaborador sueldoLimite = new Colaborador(
                "123456785", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                LocalDate.of(1990, 3, 15), LocalDate.of(2020, 3, 1),
                "Analista", "Tecnología", 1);
        System.out.println("Imponible: " + sueldoLimite.calcularImponible());
        System.out.println("Salud: " + sueldoLimite.calcularDescuentoSalud());
        System.out.println("AFP: " + sueldoLimite.calcularDescuentoAfp());
        System.out.println("Líquido: " + sueldoLimite.calcularSueldoLiquido());
    }
}
