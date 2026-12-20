package excepciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Proporciona métodos estáticos para validar y convertir datos de entrada.
 */
public final class Validador {

    // ===== ATRIBUTOS =====

    // La consigna del examen pide el formato DD-MM-YYYY.
    // El modo estricto rechaza fechas inexistentes como 31-02-2026; requiere "uuuu" para el año.
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd-MM-uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    // ===== CONSTRUCTORES =====

    private Validador() {
    }

    // ===== MÉTODOS =====

    /**
     * Valida que el texto no sea nulo ni esté en blanco y elimina espacios
     * en sus extremos.
     *
     * @param texto texto que se validará
     * @param campo nombre del campo para el mensaje de error
     * @return texto sin espacios en los extremos
     * @throws DatoInvalidoException si el texto es nulo o está en blanco
     */
    public static String validarTextoObligatorio(String texto, String campo) {
        if (texto == null || texto.isBlank()) {
            throw new DatoInvalidoException("El campo " + campo + " es obligatorio.");
        }
        return texto.trim();
    }

    /**
     * Comprueba que el texto contenga únicamente letras y espacios.
     * Acepta letras acentuadas y la ñ.
     *
     * @param texto texto que se comprobará
     * @return true si contiene solo letras y espacios; false si es nulo o contiene otro carácter
     */
    public static boolean contieneSoloLetrasYEspacios(String texto) {
        if (texto == null) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (!Character.isLetter(caracter) && caracter != ' ') {
                return false;
            }
        }
        return true;
    }

    /**
     * Valida que el titular contenga al menos dos caracteres y únicamente letras y espacios.
     * Solo se admiten letras (incluidas tildes y ñ) y espacios; se rechazan
     * apóstrofos y guiones. Los espacios repetidos se dejan en uno.
     *
     * @param texto texto que se validará
     * @param campo nombre del campo para el mensaje de error
     * @return texto sin espacios en los extremos y con los espacios repetidos reducidos
     * @throws DatoInvalidoException si el texto tiene menos de dos caracteres o contiene caracteres que no son letras ni espacios
     */
    public static String validarSoloLetras(String texto, String campo) {
        String textoValidado = validarTextoObligatorio(texto, campo);
        if (!contieneSoloLetrasYEspacios(textoValidado)) {
            throw new DatoInvalidoException("El campo " + campo
                    + " solo puede contener letras y espacios. Se ingresó: '" + texto + "'");
        }
        StringBuilder textoNormalizado = new StringBuilder();
        for (int i = 0; i < textoValidado.length(); i++) {
            char caracter = textoValidado.charAt(i);
            if (caracter != ' ' || textoNormalizado.length() == 0
                    || textoNormalizado.charAt(textoNormalizado.length() - 1) != ' ') {
                textoNormalizado.append(caracter);
            }
        }
        if (textoNormalizado.length() < 2) {
            throw new DatoInvalidoException("El campo " + campo
                    + " debe tener al menos 2 caracteres. Se ingresó: '" + texto + "'");
        }
        return textoNormalizado.toString();
    }

    /**
     * Valida texto de al menos dos caracteres compuesto únicamente por letras,
     * dígitos y espacios, y reduce los espacios repetidos a uno.
     *
     * @param texto texto que se validará
     * @param campo nombre del campo para el mensaje de error
     * @return texto normalizado, sin espacios en los extremos ni repeticiones
     * @throws DatoInvalidoException si el texto tiene menos de dos caracteres o contiene caracteres no permitidos
     */
    public static String validarTextoAlfanumerico(String texto, String campo) {
        String textoValidado = validarTextoObligatorio(texto, campo);
        StringBuilder textoNormalizado = new StringBuilder();
        for (int i = 0; i < textoValidado.length(); i++) {
            char caracter = textoValidado.charAt(i);
            if (!Character.isLetter(caracter) && !Character.isDigit(caracter) && caracter != ' ') {
                throw new DatoInvalidoException("El campo " + campo
                        + " solo puede contener letras, dígitos y espacios. Se ingresó: '" + texto + "'");
            }
            if (caracter != ' ' || textoNormalizado.length() == 0
                    || textoNormalizado.charAt(textoNormalizado.length() - 1) != ' ') {
                textoNormalizado.append(caracter);
            }
        }
        if (textoNormalizado.length() < 2) {
            throw new DatoInvalidoException("El campo " + campo
                    + " debe tener al menos 2 caracteres. Se ingresó: '" + texto + "'");
        }
        return textoNormalizado.toString();
    }

    /**
     * Valida y convierte un texto a un número entero.
     *
     * @param texto texto que se convertirá
     * @param campo nombre del campo para el mensaje de error
     * @return número entero convertido
     * @throws DatoInvalidoException si el texto es obligatorio, no representa un entero o supera el máximo permitido
     */
    public static int parsearEntero(String texto, String campo) {
        String textoValidado = validarTextoObligatorio(texto, campo);
        try {
            return Integer.parseInt(textoValidado);
        } catch (NumberFormatException e) {
            if (esSoloDigitos(textoValidado)) {
                throw new DatoInvalidoException("El campo " + campo + " supera el máximo permitido ("
                        + Integer.MAX_VALUE + "). Se ingresó: '" + texto + "'", e);
            }
            throw new DatoInvalidoException(
                    "El campo " + campo + " debe ser un número entero. Se ingresó: '" + texto + "'", e);
        }
    }

    /**
     * Comprueba que el texto contenga dígitos y, opcionalmente, un signo menos inicial.
     *
     * @param texto texto que se comprobará
     * @return true si contiene uno o más dígitos con un signo menos opcional al inicio
     */
    private static boolean esSoloDigitos(String texto) {
        int inicio = 0;
        if (texto.startsWith("-")) {
            inicio = 1;
        }
        if (inicio == texto.length()) {
            return false;
        }
        for (int i = inicio; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Valida y convierte un texto a un entero mayor que cero.
     *
     * @param texto texto que se convertirá
     * @param campo nombre del campo para el mensaje de error
     * @return número entero positivo
     * @throws DatoInvalidoException si el texto no representa un entero mayor que cero
     */
    public static int parsearEnteroPositivo(String texto, String campo) {
        int numero = parsearEntero(texto, campo);
        if (numero <= 0) {
            throw new DatoInvalidoException(
                    "El campo " + campo + " debe ser mayor que 0. Se ingresó: " + numero);
        }
        return numero;
    }

    /**
     * Valida y convierte un texto a un entero no negativo.
     *
     * @param texto texto que se convertirá
     * @param campo nombre del campo para el mensaje de error
     * @return número entero no negativo
     * @throws DatoInvalidoException si el texto no representa un entero no negativo
     */
    public static int parsearEnteroNoNegativo(String texto, String campo) {
        int numero = parsearEntero(texto, campo);
        if (numero < 0) {
            throw new DatoInvalidoException(
                    "El campo " + campo + " no puede ser negativo. Se ingresó: " + numero);
        }
        return numero;
    }

    /**
     * Convierte una respuesta afirmativa o negativa a un valor booleano.
     *
     * @param texto respuesta que se interpretará
     * @return true para S y false para N, sin distinguir mayúsculas
     * @throws DatoInvalidoException si la respuesta no es S o N
     */
    public static boolean parsearSiNo(String texto) {
        if (texto != null) {
            String respuesta = texto.trim();
            if (respuesta.equalsIgnoreCase("S")) {
                return true;
            }
            if (respuesta.equalsIgnoreCase("N")) {
                return false;
            }
        }
        throw new DatoInvalidoException("Responda S o N.");
    }

    /**
     * Valida que el valor no sea nulo y sea mayor que cero.
     *
     * @param valor valor que se validará
     * @param campo nombre del campo para el mensaje de error
     * @throws DatoInvalidoException si el valor es nulo o menor o igual a cero
     */
    public static void validarPositivo(Integer valor, String campo) {
        if (valor == null || valor <= 0) {
            throw new DatoInvalidoException("El campo " + campo + " debe ser mayor que 0.");
        }
    }

    /**
     * Valida y convierte una fecha en formato {@code DD-MM-YYYY}.
     *
     * @param texto fecha que se convertirá
     * @return fecha convertida
     * @throws FechaInvalidaException si la fecha está vacía, no existe o no tiene el formato esperado
     */
    public static LocalDate parsearFecha(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new FechaInvalidaException("La fecha es obligatoria. Use el formato DD-MM-YYYY.");
        }
        if (texto.contains("/") || texto.contains(".")) {
            throw new FechaInvalidaException(
                    "Use guiones (-) como separador, por ejemplo 20-12-2008. Se ingresó: '" + texto + "'");
        }
        try {
            return LocalDate.parse(texto.trim(), FORMATO_FECHA);
        } catch (DateTimeParseException e) {
            if (tieneFormatoFecha(texto.trim())) {
                throw new FechaInvalidaException(
                        "La fecha '" + texto + "' no existe en el calendario.", e);
            }
            throw new FechaInvalidaException(
                    "La fecha '" + texto + "' no es válida. Use una fecha real con el formato DD-MM-YYYY.", e);
        }
    }

    private static boolean tieneFormatoFecha(String texto) {
        if (texto.length() != 10 || texto.charAt(2) != '-' || texto.charAt(5) != '-') {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (i != 2 && i != 5 && (texto.charAt(i) < '0' || texto.charAt(i) > '9')) {
                return false;
            }
        }
        return true;
    }

    /**
     * Formatea una fecha como {@code dd-MM-yyyy}.
     *
     * @param fecha fecha que se formateará
     * @return fecha formateada
     * @throws FechaInvalidaException si la fecha es nula
     */
    public static String formatearFecha(LocalDate fecha) {
        if (fecha == null) {
            throw new FechaInvalidaException("La fecha es obligatoria.");
        }
        return fecha.format(FORMATO_FECHA);
    }

    /**
     * Valida un RUT chileno sin puntos ni guion y normaliza su verificador a
     * mayúscula.
     *
     * @param texto RUT que se validará
     * @return RUT normalizado, compuesto por el cuerpo y el dígito verificador
     * @throws DatoInvalidoException si el texto es nulo o está en blanco
     * @throws RutInvalidoException si el formato o el dígito verificador no son válidos
     */
    public static String validarRut(String texto) {
        String rut = validarTextoObligatorio(texto, "RUT");
        if (rut.contains(".") || rut.contains("-")) {
            throw new RutInvalidoException(
                    "Ingrese el RUT sin puntos ni guion, por ejemplo 123456785.");
        }
        if (rut.length() != 8 && rut.length() != 9) {
            throw new RutInvalidoException("El RUT debe tener 8 o 9 caracteres.");
        }

        String rutNormalizado = rut.toUpperCase();
        String cuerpo = rutNormalizado.substring(0, rutNormalizado.length() - 1);
        for (int i = 0; i < cuerpo.length(); i++) {
            if (cuerpo.charAt(i) < '0' || cuerpo.charAt(i) > '9') {
                throw new RutInvalidoException("El cuerpo del RUT debe contener solo dígitos.");
            }
        }
        // Se rechazan RUT como 000000000 o 012345674, con verificador válido pero inexistentes.
        if (cuerpo.charAt(0) == '0') {
            throw new RutInvalidoException("El RUT no puede comenzar con 0.");
        }

        char verificador = rutNormalizado.charAt(rutNormalizado.length() - 1);
        if ((verificador < '0' || verificador > '9') && verificador != 'K') {
            throw new RutInvalidoException("El dígito verificador debe ser un dígito o K.");
        }
        if (verificador != calcularDigitoVerificador(cuerpo)) {
            throw new RutInvalidoException(
                    "El dígito verificador no es válido para el RUT ingresado.");
        }
        return rutNormalizado;
    }

    /**
     * Calcula el dígito verificador del cuerpo de un RUT usando módulo 11.
     *
     * @param cuerpo cuerpo numérico del RUT
     * @return dígito verificador calculado
     */
    private static char calcularDigitoVerificador(String cuerpo) {
        int suma = 0;
        int factor = 2;
        // Se recorren los dígitos desde la derecha hacia la izquierda.
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            // Cada dígito se multiplica por el factor correspondiente.
            suma += (cuerpo.charAt(i) - '0') * factor;
            // Los factores avanzan de 2 a 7 y luego vuelven a 2.
            factor++;
            if (factor > 7) {
                factor = 2;
            }
        }
        // Se obtiene el complemento a 11 del resto de la suma.
        int resultado = 11 - (suma % 11);
        // En módulo 11, 11 se representa como 0 y 10 como K.
        if (resultado == 11) {
            return '0';
        }
        if (resultado == 10) {
            return 'K';
        }
        return (char) ('0' + resultado);
    }

    /**
     * Formatea un RUT normalizado como XX.XXX.XXX-X.
     *
     * @param rutNormalizado RUT con cuerpo numérico y verificador
     * @return RUT con puntos de miles y guion antes del verificador
     * @throws DatoInvalidoException si el RUT es nulo o está en blanco
     * @throws RutInvalidoException si el RUT normalizado no es válido
     */
    public static String formatearRut(String rutNormalizado) {
        String rutValidado = validarRut(rutNormalizado);
        String cuerpo = rutValidado.substring(0, rutValidado.length() - 1);
        char verificador = rutValidado.charAt(rutValidado.length() - 1);
        StringBuilder rutFormateado = new StringBuilder();
        for (int i = 0; i < cuerpo.length(); i++) {
            if (i > 0 && (cuerpo.length() - i) % 3 == 0) {
                rutFormateado.append('.');
            }
            rutFormateado.append(cuerpo.charAt(i));
        }
        rutFormateado.append('-').append(verificador);
        return rutFormateado.toString();
    }

    /**
     * Formatea un monto con separadores de miles según la configuración de
     * Chile.
     *
     * @param monto monto que se formateará
     * @return monto con puntos como separadores de miles
     */
    public static String formatearMonto(long monto) {
        return NumberFormat.getIntegerInstance(Locale.of("es", "CL")).format(monto);
    }
}
