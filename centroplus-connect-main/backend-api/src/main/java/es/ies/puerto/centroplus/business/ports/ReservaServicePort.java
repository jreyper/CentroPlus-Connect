package es.ies.puerto.centroplus.business.ports;
import es.ies.puerto.centroplus.domain.model.Reserva;
import java.util.List;
import java.util.Optional;
/**
 * Contrato que define las funcionalidades disponibles para la gestión de reservas
 * @author jreyper
 * @version 1.0.0
 */
public interface ReservaServicePort {
    /**
     * Obtiene todas las reservas registradas.
     * @return colección de reservas
     */
    List<Reserva> findAll();
    /**
     * Busca una reserva mediante su identificador.
     * @param id identificador de la reserva
     * @return reserva encontrada si existe
     */
    Optional<Reserva> findById(Long id);
    /**
     * Almacena una nueva reserva.
     * @param reserva reserva a registrar
     * @return reserva persistida
     */
    Reserva save(Reserva reserva);
    /**
     * Modifica los datos de una reserva existente.
     * @param id identificador de la reserva
     * @param reserva información actualizada
     * @return reserva modificada cuando exista
     */
    Optional<Reserva> update(Long id, Reserva reserva);
    /**
     * Elimina una reserva utilizando su identificador.
     * @param id identificador de la reserva
     * @return true si la eliminación se realiza correctamente
     */
    boolean delete(Long id);
}