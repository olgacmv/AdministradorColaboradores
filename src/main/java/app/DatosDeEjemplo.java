package app;

import colaboradores.Colaborador;
import colaboradores.Empresa;
import colaboradores.Genero;
import java.time.LocalDate;

/**
 * Crea la empresa con los colaboradores de ejemplo usados por el menú y por los casos de prueba.
 */
public final class DatosDeEjemplo {

    private DatosDeEjemplo() {
    }

    public static Empresa crearEmpresa() {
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
}
