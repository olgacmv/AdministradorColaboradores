package colaboradores;

import excepciones.ExcepcionNegocio;

/**
 * Excepción de negocio del sistema.
 */
public class ColaboradorInactivoException extends ExcepcionNegocio {

    /**
     * Crea una excepción para un colaborador inactivo.
     *
     * @param mensaje descripción del error
     */
    public ColaboradorInactivoException(String mensaje) {
        super(mensaje);
    }
}
