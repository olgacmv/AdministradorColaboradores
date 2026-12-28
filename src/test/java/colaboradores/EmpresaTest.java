package colaboradores;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import app.DatosDeEjemplo;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EmpresaTest {

    @Test
    @DisplayName("Crea una empresa con seis colaboradores, cuatro activos y dos inactivos")
    void creaEmpresaDeEjemplo() {
        Empresa empresa = DatosDeEjemplo.crearEmpresa();

        assertEquals(6, empresa.cantidad());
        assertEquals(4, empresa.getActivos().size());
        assertEquals(2, empresa.getInactivos().size());
    }

    @Test
    @DisplayName("Rechaza agregar un RUT repetido")
    void rechazaRutRepetido() {
        Empresa empresa = DatosDeEjemplo.crearEmpresa();
        Colaborador existente = empresa.buscarPorRut("187654327");

        assertThrows(RutDuplicadoException.class, () -> empresa.agregar(existente));
    }

    @Test
    @DisplayName("Rechaza buscar un RUT no registrado")
    void rechazaRutNoRegistrado() {
        Empresa empresa = DatosDeEjemplo.crearEmpresa();

        assertThrows(ColaboradorNoEncontradoException.class,
                () -> empresa.buscarPorRut("198765430"));
    }

    @Test
    @DisplayName("Desactivar un colaborador conserva la cantidad y lo pasa a inactivos")
    void desactivaColaboradorSinCambiarCantidad() {
        Empresa empresa = DatosDeEjemplo.crearEmpresa();
        int cantidadInicial = empresa.cantidad();
        String rut = empresa.getActivos().get(0).getRut();

        empresa.desactivar(rut);

        assertEquals(cantidadInicial, empresa.cantidad());
        assertTrue(empresa.getInactivos().stream().anyMatch(colaborador -> colaborador.getRut().equals(rut)));
    }

    @Test
    @DisplayName("Limpiar la lista de activos no modifica la empresa")
    void protegeEncapsulamientoDeListaActivos() {
        Empresa empresa = DatosDeEjemplo.crearEmpresa();
        List<Colaborador> activos = empresa.getActivos();

        activos.clear();

        assertEquals(4, empresa.getActivos().size());
        assertEquals(6, empresa.cantidad());
    }
}
