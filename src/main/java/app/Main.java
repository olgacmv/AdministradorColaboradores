package app;

import colaboradores.Colaborador;
import colaboradores.ColaboradorInactivoException;
import colaboradores.ColaboradorNoEncontradoException;
import colaboradores.Empresa;
import colaboradores.Genero;
import colaboradores.Persona;
import colaboradores.RutDuplicadoException;
import excepciones.DatoInvalidoException;
import excepciones.FechaInvalidaException;
import excepciones.RutInvalidoException;
import excepciones.Validador;
import java.time.LocalDate;
import java.util.List;

/**
 * Ejecuta casos de demostración de la librería de validación.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        casosLibreria();
        casosColaborador();
        casosEmpresa();
        casosDemostraciones();
        Empresa empresa = crearEmpresaConDatosDeEjemplo();
        new Menu(empresa).iniciar();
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

        System.out.println("--- Caso 25: fecha de nacimiento para menor de edad ---");
        try {
            Colaborador.validarFechaNacimiento(LocalDate.now().minusYears(16));
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 26: fecha de nacimiento con más de 100 años ---");
        try {
            Colaborador.validarFechaNacimiento(Validador.parsearFecha("01-01-1800"));
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 27: edad mínima aceptada ---");
        Colaborador.validarFechaNacimiento(LocalDate.now().minusYears(18));
        System.out.println("Edad mínima aceptada");

        System.out.println("--- Caso 28: nombre de un carácter ---");
        try {
            Validador.validarSoloLetras("q", "nombre");
        } catch (DatoInvalidoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 29: fecha con separadores incorrectos ---");
        try {
            Validador.parsearFecha("20/12/2008");
        } catch (FechaInvalidaException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }

    private static Empresa crearEmpresaConDatosDeEjemplo() {
        Empresa empresa = new Empresa();
        empresa.agregar(new Colaborador("187654327", "Camila", "Rojas", "Mella",
                Genero.FEMENINO, LocalDate.of(1992, 4, 12), LocalDate.of(2018, 3, 5),
                "Analista de Datos", "Tecnología", 850000));
        empresa.agregar(new Colaborador("16543210K", "Diego", "Muñoz", "Pérez",
                Genero.MASCULINO, LocalDate.of(1987, 9, 20), LocalDate.of(2015, 6, 1),
                "Jefe de Operaciones", "Operaciones", 1200000));
        empresa.agregar(new Colaborador("201234565", "Valentina", "Soto", "Lagos",
                Genero.FEMENINO, LocalDate.of(1998, 1, 8), LocalDate.of(2020, 2, 10),
                "Diseñadora", "Marketing", 780000));
        empresa.agregar(new Colaborador("219876548", "Matías", "Vega", "Silva",
                Genero.MASCULINO, LocalDate.of(1995, 11, 3), LocalDate.of(2019, 8, 12),
                "Técnico de Soporte", "Tecnología", 690000));
        empresa.agregar(new Colaborador("156789011", "Andrea", "Pino", "Castro",
                Genero.FEMENINO, LocalDate.of(1980, 7, 25), LocalDate.of(2010, 4, 1),
                "Contadora", "Finanzas", 1100000));
        empresa.agregar(new Colaborador("173456786", "Tomás", "Fuentes", "Reyes",
                Genero.OTRO, LocalDate.of(2000, 2, 14), LocalDate.of(2022, 5, 16),
                "Asistente Administrativo", "Administración", 620000));
        empresa.desactivar("219876548");
        empresa.desactivar("173456786");
        return empresa;
    }

    private static void casosEmpresa() {
        System.out.println("--- Caso 30: empresa de ejemplo ---");
        Empresa empresa = crearEmpresaConDatosDeEjemplo();
        System.out.println("Total: " + empresa.cantidad());
        System.out.println("Activos: " + empresa.getActivos().size());
        for (int i = 0; i < empresa.getActivos().size(); i++) {
            System.out.println(empresa.getActivos().get(i).getResumen());
        }
        System.out.println("Inactivos: " + empresa.getInactivos().size());
        for (int i = 0; i < empresa.getInactivos().size(); i++) {
            System.out.println(empresa.getInactivos().get(i).getResumen());
        }

        System.out.println("--- Caso 31: agregar RUT repetido ---");
        try {
            empresa.agregar(new Colaborador("187654327", "Camila", "Rojas", "Mella",
                    Genero.FEMENINO, LocalDate.of(1992, 4, 12), LocalDate.of(2018, 3, 5),
                    "Analista de Datos", "Tecnología", 850000));
        } catch (RutDuplicadoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 32: buscar RUT no registrado ---");
        try {
            empresa.buscarPorRut("198765430");
        } catch (ColaboradorNoEncontradoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 33: desactivar colaborador activo ---");
        String rutDesactivado = empresa.getActivos().get(0).getRut();
        empresa.desactivar(rutDesactivado);
        System.out.println("Activos: " + empresa.getActivos().size());
        System.out.println("Inactivos: " + empresa.getInactivos().size());
        System.out.println("Total: " + empresa.cantidad());

        System.out.println("--- Caso 34: desactivar nuevamente ---");
        try {
            empresa.desactivar(rutDesactivado);
        } catch (ColaboradorInactivoException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        System.out.println("--- Caso 35: proteger el encapsulamiento ---");
        List<Colaborador> activos = empresa.getActivos();
        activos.clear();
        System.out.println("Activos en la empresa tras limpiar la copia: " + empresa.getActivos().size());
    }

    private static void casosDemostraciones() {
        System.out.println("--- Caso 36: errores lógicos ---");
        DemostracionErrores.demostrarErroresLogicos();

        System.out.println("--- Caso 37: excepción frente a otros errores ---");
        DemostracionErrores.demostrarExcepcionVsError();

        System.out.println("--- Caso 38: captura genérica frente a específica ---");
        DemostracionErrores.compararCapturaGenericaYEspecifica();

        System.out.println("--- Caso 39: orden de try/catch/finally ---");
        DemostracionErrores.demostrarOrdenTryCatchFinally();
    }
}
