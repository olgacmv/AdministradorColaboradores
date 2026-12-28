package excepciones;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ValidadorTest {

    @Test
    @DisplayName("Parsea una fecha válida")
    void parseaFechaValida() {
        assertEquals(LocalDate.of(1990, 3, 15), Validador.parsearFecha("15-03-1990"));
    }

    @Test
    @DisplayName("Rechaza fechas inexistentes y con formato incorrecto")
    void rechazaFechasInvalidas() {
        assertThrows(FechaInvalidaException.class, () -> Validador.parsearFecha("31-02-2026"));
        assertThrows(FechaInvalidaException.class, () -> Validador.parsearFecha("15/03/1990"));
    }

    @Test
    @DisplayName("Formatea RUT de ocho dígitos, siete dígitos y con K minúscula")
    void formateaRut() {
        assertEquals("12.345.678-5", Validador.formatearRut(Validador.validarRut("123456785")));
        assertEquals("1.234.567-4", Validador.formatearRut(Validador.validarRut("12345674")));
        assertEquals("15.000.005-K", Validador.formatearRut(Validador.validarRut("15000005k")));
    }

    @Test
    @DisplayName("Rechaza RUT con verificador incorrecto o que comienza con cero")
    void rechazaRutInvalido() {
        assertThrows(RutInvalidoException.class, () -> Validador.validarRut("123456784"));
        assertThrows(RutInvalidoException.class, () -> Validador.validarRut("000000000"));
    }

    @Test
    @DisplayName("Rechaza RUT ingresado con puntos y guion")
    void rechazaRutConFormato() {
        assertThrows(RutInvalidoException.class, () -> Validador.validarRut("12.345.678-5"));
    }

    @Test
    @DisplayName("Rechaza nombres de un carácter y nombres con números")
    void rechazaTextoNoValidoComoNombre() {
        assertThrows(DatoInvalidoException.class, () -> Validador.validarSoloLetras("q", "nombre"));
        assertThrows(DatoInvalidoException.class, () -> Validador.validarSoloLetras("Juan2", "nombre"));
    }

    @Test
    @DisplayName("Normaliza espacios en texto alfanumérico")
    void normalizaTextoAlfanumerico() {
        assertEquals("Analista de Datos 2",
                Validador.validarTextoAlfanumerico("Analista   de Datos 2", "cargo"));
    }

    @Test
    @DisplayName("Rechaza un entero que supera el máximo")
    void rechazaEnteroFueraDeRango() {
        assertThrows(DatoInvalidoException.class,
                () -> Validador.parsearEntero("9999999999", "sueldo base"));
    }

    @Test
    @DisplayName("Interpreta respuestas afirmativas y negativas")
    void interpretaRespuestasSiNo() {
        assertTrue(Validador.parsearSiNo("s"));
        assertFalse(Validador.parsearSiNo("N"));
        assertThrows(DatoInvalidoException.class, () -> Validador.parsearSiNo("quizás"));
    }
}
