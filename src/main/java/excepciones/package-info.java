/**
 * Librería reutilizada de la Evaluación 3 (AppCuentaCorriente), diseñada para
 * ser reutilizada en otros proyectos. En el examen final se adaptó el formato
 * de fecha a DD-MM-YYYY y se agregaron la validación y el formato del RUT chileno
 * (RutInvalidoException), validarTextoAlfanumerico y parsearSiNo.
 *
 * <p>Clases incluidas:
 * <ul>
 *   <li>{@link excepciones.ExcepcionNegocio}: superclase de las excepciones de negocio.</li>
 *   <li>{@link excepciones.DatoInvalidoException}: indica que un dato no cumple las reglas.</li>
 *   <li>{@link excepciones.FechaInvalidaException}: indica que una fecha no es válida.</li>
 *   <li>{@link excepciones.RutInvalidoException}: indica que un RUT chileno no es válido.</li>
 *   <li>{@link excepciones.Validador}: valida y convierte textos, números y fechas; incluye
 *       {@code contieneSoloLetrasYEspacios}, {@code validarSoloLetras},
 *       {@code validarTextoAlfanumerico}, {@code validarRut}, {@code formatearRut}
 *       {@code formatearMonto} y {@code parsearSiNo}.</li>
 * </ul>
 *
 * <p>Para extender la librería, otro proyecto puede crear sus propias
 * excepciones de negocio heredando de {@link excepciones.ExcepcionNegocio}.
 * Para reutilizarla, copie el paquete {@code excepciones} al proyecto destino
 * o expórtelo como archivo JAR desde IntelliJ mediante
 * {@code File > Project Structure > Artifacts}.
 */
package excepciones;
