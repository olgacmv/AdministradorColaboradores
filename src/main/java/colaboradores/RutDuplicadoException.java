package colaboradores;

import excepciones.ExcepcionNegocio;

/**
 * Excepción de negocio del sistema para un RUT duplicado.
 */
public class RutDuplicadoException extends ExcepcionNegocio {

    /**
     * Crea una excepción para un RUT duplicado.
     *
     * @param mensaje descripción del error
     */
    public RutDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
