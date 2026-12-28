package colaboradores;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import excepciones.DatoInvalidoException;
import excepciones.FechaInvalidaException;
import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ColaboradorTest {

    private Colaborador crearColaboradorValido(int sueldoBase) {
        LocalDate hoy = LocalDate.now();
        return new Colaborador("123456785", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                hoy.minusYears(30), hoy.minusYears(5), "Analista", "Tecnología", sueldoBase);
    }

    @Test
    @DisplayName("Calcula el sueldo líquido con base de 500000")
    void calculaSueldoLiquidoBaseQuinientosMil() {
        assertEquals(532250, crearColaboradorValido(500000).calcularSueldoLiquido());
    }

    @Test
    @DisplayName("Redondea el sueldo líquido con base de uno")
    void calculaSueldoLiquidoConRedondeo() {
        assertEquals(117251, crearColaboradorValido(1).calcularSueldoLiquido());
    }

    @Test
    @DisplayName("Devuelve el nombre completo en el orden indicado")
    void devuelveNombreCompleto() {
        assertEquals("Juan, Soto, Pérez", crearColaboradorValido(500000).getNombreCompleto());
    }

    @Test
    @DisplayName("Devuelve el RUT con formato XX.XXX.XXX-X")
    void devuelveRutFormateado() {
        assertTrue(crearColaboradorValido(500000).getRutFormateado()
                .matches("\\d{2}\\.\\d{3}\\.\\d{3}-[\\dK]"));
    }

    @Test
    @DisplayName("Rechaza ingreso antes de cumplir 18 años")
    void rechazaIngresoAntesDeEdadMinima() {
        LocalDate hoy = LocalDate.now();
        assertThrows(FechaInvalidaException.class, () -> new Colaborador(
                "123456785", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                hoy.minusYears(25), hoy.minusYears(8),
                "Analista", "Tecnología", 500000));
    }

    @Test
    @DisplayName("Rechaza una fecha de ingreso futura")
    void rechazaFechaIngresoFutura() {
        LocalDate hoy = LocalDate.now();
        assertThrows(FechaInvalidaException.class, () -> new Colaborador(
                "123456785", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                hoy.minusYears(30), hoy.plusDays(1),
                "Analista", "Tecnología", 500000));
    }

    @Test
    @DisplayName("Rechaza sueldo base cero")
    void rechazaSueldoBaseCero() {
        assertThrows(DatoInvalidoException.class, () -> crearColaboradorValido(0));
    }

    @Test
    @DisplayName("Rechaza edad mayor a 100 años")
    void rechazaEdadMayorAMaxima() {
        assertThrows(FechaInvalidaException.class, () -> new Colaborador(
                "123456785", "Juan", "Pérez", "Soto", Genero.MASCULINO,
                LocalDate.now().minusYears(100).minusDays(1), LocalDate.now().minusYears(5),
                "Analista", "Tecnología", 500000));
    }

    @Test
    @DisplayName("Desactiva al colaborador y rechaza desactivarlo nuevamente")
    void desactivaUnaSolaVez() {
        Colaborador colaborador = crearColaboradorValido(500000);

        assertTrue(colaborador.getActivo());
        colaborador.desactivar();
        assertFalse(colaborador.getActivo());
        assertThrows(ColaboradorInactivoException.class, colaborador::desactivar);
    }
}
