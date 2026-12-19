package colaboradores;

import excepciones.Validador;
import java.util.ArrayList;
import java.util.List;

/**
 * Administra la colección de colaboradores de la empresa.
 */
public class Empresa {

    // ===== ATRIBUTOS =====

    private final ArrayList<Colaborador> colaboradores;

    // ===== CONSTRUCTORES =====

    /**
     * Crea una empresa sin colaboradores.
     */
    public Empresa() {
        colaboradores = new ArrayList<>();
    }

    // ===== MÉTODOS =====

    /**
     * Agrega un colaborador si su RUT aún no está registrado.
     *
     * @param colaborador colaborador que se agregará
     * @throws RutDuplicadoException si ya existe un colaborador con ese RUT
     */
    public void agregar(Colaborador colaborador) {
        String rut = colaborador.getRut();
        if (existeRut(rut)) {
            throw new RutDuplicadoException(
                    "Ya existe un colaborador con el RUT " + Validador.formatearRut(rut) + ".");
        }
        colaboradores.add(colaborador);
    }

    /**
     * Comprueba si existe un colaborador con el RUT normalizado indicado.
     *
     * @param rutNormalizado RUT sin puntos ni guion
     * @return true si existe
     */
    public boolean existeRut(String rutNormalizado) {
        for (int i = 0; i < colaboradores.size(); i++) {
            if (colaboradores.get(i).getRut().equals(rutNormalizado)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Busca un colaborador por su RUT normalizado.
     *
     * @param rutNormalizado RUT sin puntos ni guion
     * @return colaborador encontrado
     * @throws ColaboradorNoEncontradoException si no existe el RUT
     */
    public Colaborador buscarPorRut(String rutNormalizado) {
        for (int i = 0; i < colaboradores.size(); i++) {
            Colaborador colaborador = colaboradores.get(i);
            if (colaborador.getRut().equals(rutNormalizado)) {
                return colaborador;
            }
        }
        throw new ColaboradorNoEncontradoException(
                "No existe un colaborador con el RUT "
                        + Validador.formatearRut(rutNormalizado) + ".");
    }

    /**
     * Desactiva al colaborador con el RUT indicado.
     *
     * @param rutNormalizado RUT sin puntos ni guion
     * @throws ColaboradorNoEncontradoException si no existe el RUT
     * @throws ColaboradorInactivoException si el colaborador ya está inactivo
     */
    public void desactivar(String rutNormalizado) {
        buscarPorRut(rutNormalizado).desactivar();
    }

    /**
     * Obtiene una copia de la lista de colaboradores activos.
     *
     * @return nueva lista de colaboradores activos
     */
    public List<Colaborador> getActivos() {
        List<Colaborador> activos = new ArrayList<>();
        for (int i = 0; i < colaboradores.size(); i++) {
            Colaborador colaborador = colaboradores.get(i);
            if (colaborador.getActivo()) {
                activos.add(colaborador);
            }
        }
        return activos;
    }

    /**
     * Obtiene una copia de la lista de colaboradores inactivos.
     *
     * @return nueva lista de colaboradores inactivos
     */
    public List<Colaborador> getInactivos() {
        List<Colaborador> inactivos = new ArrayList<>();
        for (int i = 0; i < colaboradores.size(); i++) {
            Colaborador colaborador = colaboradores.get(i);
            if (!colaborador.getActivo()) {
                inactivos.add(colaborador);
            }
        }
        return inactivos;
    }

    /**
     * Obtiene la cantidad total de colaboradores registrados.
     *
     * @return cantidad de colaboradores
     */
    public int cantidad() {
        return colaboradores.size();
    }
}
