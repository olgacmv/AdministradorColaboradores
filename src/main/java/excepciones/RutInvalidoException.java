package excepciones;

/**
 * Indica que un RUT chileno tiene un formato o dígito verificador inválido.
 */
public class RutInvalidoException extends ExcepcionNegocio {

    /**
     * Crea una excepción para un RUT inválido.
     *
     * @param mensaje descripción del error
     */
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }

    /**
     * Crea una excepción para un RUT inválido con su causa original.
     *
     * @param mensaje descripción del error
     * @param causa excepción que originó el error
     */
    public RutInvalidoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
