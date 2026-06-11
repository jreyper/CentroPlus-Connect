package es.ies.puerto.centroplus.business.ports;
import java.util.List;
import java.util.Optional;
import es.ies.puerto.centroplus.domain.model.Incidencia;
/**
 * Contrato que establece las operaciones disponibles para la gestión de incidencias
 * @author jreyper
 * @version 1.0.0
 */
public interface IncidenciaServicePort {
    /**
     * Recupera todas las incidencias registradas.
     * @return listado de incidencias
     */
    List<Incidencia> findAll();
    /**
     * Localiza una incidencia a partir de su identificador.
     * @param id identificador de la incidencia
     * @return incidencia encontrada si existe
     */
    Optional<Incidencia> findById(Long id);
    /**
     * Registra una nueva incidencia.
     * @param incidencia incidencia a almacenar
     * @return incidencia persistida
     */
    Incidencia save(Incidencia incidencia);
    /**
     * Realiza cambios sobre una incidencia existente.
     * @param id identificador de la incidencia
     * @param incidencia datos actualizados
     * @return incidencia modificada cuando exista
     */
    Optional<Incidencia> update(Long id, Incidencia incidencia);
    /**
     * Elimina una incidencia utilizando su identificador.
     * @param id identificador de la incidencia
     * @return true si la operación finaliza correctamente
     */
    boolean delete(Long id);
}