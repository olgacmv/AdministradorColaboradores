package colaboradores;

import excepciones.ExcepcionNegocio;

/**
 * Excepción de negocio del sistema para un colaborador no encontrado.
 */
public class ColaboradorNoEncontradoException extends ExcepcionNegocio {

    /**
     * Crea una excepción para un colaborador no encontrado.
     *
     * @param mensaje descripción del error
     */
    public ColaboradorNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
