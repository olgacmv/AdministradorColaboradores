package app;

import excepciones.DatoInvalidoException;
import excepciones.FechaInvalidaException;
import excepciones.RutInvalidoException;
import excepciones.Validador;

/**
 * Ejecuta casos de demostración de la librería de validación.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        casosLibreria();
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
}
