package app;

import colaboradores.Colaborador;
import colaboradores.ColaboradorInactivoException;
import colaboradores.ColaboradorNoEncontradoException;
import colaboradores.Empresa;
import colaboradores.Genero;
import colaboradores.RutDuplicadoException;
import excepciones.DatoInvalidoException;
import excepciones.ExcepcionNegocio;
import excepciones.FechaInvalidaException;
import excepciones.RutInvalidoException;
import excepciones.Validador;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;

/**
 * Menú de consola para administrar los colaboradores de una empresa.
 */
public class Menu {

    // ===== ATRIBUTOS =====

    private final Empresa empresa;
    private final Scanner scanner;

    // ===== CONSTRUCTORES =====

    /**
     * Crea el menú para la empresa indicada.
     *
     * @param empresa empresa que se administrará
     */
    public Menu(Empresa empresa) {
        this.empresa = empresa;
        this.scanner = new Scanner(System.in);
    }

    // ===== MÉTODOS =====

    /**
     * Inicia el ciclo interactivo del menú.
     */
    public void iniciar() {
        boolean salir = false;
        // La aplicación solo termina con la opción 5, como pide la consigna.
        try {
            while (!salir) {
                mostrarMenu();
                System.out.print("Seleccione una opción: ");
                int opcion;
                try {
                    opcion = Validador.parsearEntero(scanner.nextLine(), "opción");
                } catch (DatoInvalidoException e) {
                    System.out.println("Error: " + e.getMessage());
                    continue;
                }
                if (opcion < 1 || opcion > 5) {
                    System.out.println("Opción no válida");
                    continue;
                }
                switch (opcion) {
                    case 1:
                        ingresarColaborador();
                        break;
                    case 2:
                        verColaborador();
                        break;
                    case 3:
                        eliminarColaborador();
                        break;
                    case 4:
                        estadoEmpresa();
                        break;
                    case 5:
                        System.out.println("Gracias por usar el sistema. ¡Hasta pronto!");
                        salir = true;
                        break;
                    default:
                        System.out.println("Opción no válida");
                        break;
                }
            }
        } finally {
            scanner.close();
        }
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("===== Administrador de Colaboradores =====");
        System.out.println("1. Ingresar Colaborador");
        System.out.println("2. Ver Colaborador");
        System.out.println("3. Eliminar Colaborador");
        System.out.println("4. Estado de la Empresa");
        System.out.println("5. Salir");
    }

    /**
     * Repite la pregunta hasta que la validación no lance una excepción de negocio.
     * La validación se recibe como lambda o referencia a método.
     *
     * @param mensaje mensaje que se mostrará antes de leer
     * @param validacion validación que se aplicará al texto ingresado
     * @param <T> tipo del valor validado
     * @return valor validado
     */
    private <T> T leer(String mensaje, Function<String, T> validacion) {
        while (true) {
            System.out.print(mensaje);
            try {
                return validacion.apply(scanner.nextLine());
            } catch (ExcepcionNegocio e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private String leerSoloLetras(String mensaje, String campo) {
        return leer(mensaje, texto -> Validador.validarSoloLetras(texto, campo));
    }

    private String leerAlfanumerico(String mensaje, String campo) {
        return leer(mensaje, texto -> Validador.validarTextoAlfanumerico(texto, campo));
    }

    private int leerEnteroPositivo(String mensaje, String campo) {
        return leer(mensaje, texto -> Validador.parsearEnteroPositivo(texto, campo));
    }

    private LocalDate leerFecha(String mensaje) {
        return leer(mensaje, texto -> {
            LocalDate fecha = Validador.parsearFecha(texto);
            if (fecha.isAfter(LocalDate.now())) {
                throw new FechaInvalidaException("La fecha no puede ser futura.");
            }
            return fecha;
        });
    }

    private Genero leerGenero() {
        return leer("Seleccione género: 1. Masculino  2. Femenino  3. Otro"
                        + System.lineSeparator() + "Opción: ",
                texto -> Genero.desdeOpcion(Validador.parsearEntero(texto, "opción de género")));
    }

    private String leerRut(String mensaje) {
        return leer(mensaje, Validador::validarRut);
    }

    private boolean leerSiNo(String mensaje) {
        return leer(mensaje, Validador::parsearSiNo);
    }

    private void ingresarColaborador() {
        System.out.println("--- Ingresar colaborador ---");
        String rut;
        while (true) {
            rut = leerRut("RUT sin puntos ni guion: ");
            if (!empresa.existeRut(rut)) {
                break;
            }
            System.out.println("Error: Ya existe un colaborador con el RUT "
                    + Validador.formatearRut(rut) + ".");
        }

        String nombre = leerSoloLetras("Nombre(s) (sin apellidos): ", "nombre");
        String apellidoPaterno = leerSoloLetras("Apellido paterno: ", "apellido paterno");
        String apellidoMaterno = leerSoloLetras("Apellido materno: ", "apellido materno");
        Genero genero = leerGenero();
        LocalDate fechaNacimiento;
        while (true) {
            System.out.print("Fecha de nacimiento (DD-MM-YYYY): ");
            try {
                fechaNacimiento = Validador.parsearFecha(scanner.nextLine());
                Colaborador.validarFechaNacimiento(fechaNacimiento);
                break;
            } catch (FechaInvalidaException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        LocalDate fechaIngreso;
        while (true) {
            fechaIngreso = leerFecha("Fecha de ingreso (DD-MM-YYYY): ");
            try {
                Colaborador.validarEdadIngreso(fechaNacimiento, fechaIngreso);
                break;
            } catch (FechaInvalidaException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        String cargo = leerAlfanumerico("Cargo: ", "cargo");
        String departamento = leerAlfanumerico("Departamento: ", "departamento");
        int sueldoBase = leerEnteroPositivo("Sueldo base: ", "sueldo base");
        try {
            Colaborador colaborador = new Colaborador(rut, nombre, apellidoPaterno,
                    apellidoMaterno, genero, fechaNacimiento, fechaIngreso,
                    cargo, departamento, sueldoBase);
            empresa.agregar(colaborador);
            System.out.println("Colaborador ingresado: " + colaborador.getResumen());
        } catch (DatoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (FechaInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (RutInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (RutDuplicadoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void verColaborador() {
        String rut = leerRut("RUT del colaborador: ");
        try {
            System.out.println(empresa.buscarPorRut(rut).getFicha());
        } catch (ColaboradorNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void eliminarColaborador() {
        try {
            String rut = leerRut("RUT del colaborador: ");
            Colaborador colaborador = empresa.buscarPorRut(rut);
            System.out.println(colaborador.getResumen());
            if (!colaborador.getActivo()) {
                System.out.println("El colaborador ya está inactivo.");
            } else if (leerSiNo("¿Confirma la desactivación? (S/N): ")) {
                empresa.desactivar(rut);
                System.out.println("Colaborador desactivado. No se elimina de la lista: queda como inactivo.");
            } else {
                System.out.println("Operación cancelada");
            }
        } catch (ColaboradorNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ColaboradorInactivoException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Total de colaboradores registrados: " + empresa.cantidad());
        }
    }

    private void estadoEmpresa() {
        System.out.println("[Colaboradores Activos]");
        imprimirLista(empresa.getActivos());
        System.out.println("[Colaboradores Inactivos]");
        imprimirLista(empresa.getInactivos());
    }

    private void imprimirLista(List<Colaborador> colaboradores) {
        if (colaboradores.isEmpty()) {
            System.out.println("(sin colaboradores)");
            return;
        }
        for (int i = 0; i < colaboradores.size(); i++) {
            System.out.println(colaboradores.get(i).getResumen());
        }
    }
}
