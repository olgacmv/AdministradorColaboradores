package app;

/**
 * Punto de entrada de la aplicación: inicia el menú.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        new Menu(DatosDeEjemplo.crearEmpresa()).iniciar();
    }
}
