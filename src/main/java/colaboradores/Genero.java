package colaboradores;

import excepciones.DatoInvalidoException;

/**
 * Géneros disponibles para las personas del sistema.
 */
public enum Genero {
    MASCULINO("Masculino"),
    FEMENINO("Femenino"),
    OTRO("Otro");

    // ===== ATRIBUTOS =====

    private final String descripcion;

    // ===== CONSTRUCTORES =====

    Genero(String descripcion) {
        this.descripcion = descripcion;
    }

    // ===== MÉTODOS =====

    /**
     * Obtiene la descripción visible del género.
     *
     * @return descripción del género
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Convierte la opción numérica elegida en un género.
     *
     * @param opcion opción ingresada
     * @return género correspondiente a la opción
     * @throws DatoInvalidoException si la opción no es 1, 2 o 3
     */
    public static Genero desdeOpcion(int opcion) {
        if (opcion == 1) {
            return MASCULINO;
        }
        if (opcion == 2) {
            return FEMENINO;
        }
        if (opcion == 3) {
            return OTRO;
        }
        throw new DatoInvalidoException("La opción de género debe ser 1, 2 o 3.");
    }
}
