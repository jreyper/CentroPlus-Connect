package es.ies.puerto.centroplus.business.ports;
import java.util.List;
import java.util.Optional;
import es.ies.puerto.centroplus.domain.model.Actividad;
/**
 * Contrato que define las operaciones disponibles para la gestión de actividades
 * @author jreyper
 * @version 1.0.0
 */
public interface ActividadServicePort {
    /**
     * Recupera todas las actividades registradas.
     * @return colección de actividades
     */
    List<Actividad> findAll();
    /**
     * Busca una actividad mediante su identificador.
     * @param id identificador de la actividad
     * @return actividad encontrada si existe
     */
    Optional<Actividad> findById(Long id);
    /**
     * Almacena una nueva actividad.
     * @param actividad actividad que se desea guardar
     * @return actividad persistida
     */
    Actividad save(Actividad actividad);
    /**
     * Modifica los datos de una actividad existente.
     * @param id identificador de la actividad
     * @param actividad información actualizada
     * @return actividad modificada si existe
     */
    Optional<Actividad> update(Long id, Actividad actividad);
    /**
     * Elimina una actividad utilizando su identificador.
     * @param id identificador de la actividad
     * @return true si la eliminación se realiza correctamente
     */
    boolean delete(Long id);
}