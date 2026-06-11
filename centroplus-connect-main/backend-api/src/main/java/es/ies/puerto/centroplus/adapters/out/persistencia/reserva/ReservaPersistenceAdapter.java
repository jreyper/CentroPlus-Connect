package es.ies.puerto.centroplus.adapters.out.persistencia.reserva;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import es.ies.puerto.centroplus.adapters.mapper.ReservaMapper;
import es.ies.puerto.centroplus.domain.model.Reserva;

/**
 * Componente responsable de gestionar el acceso a los datos
 * relacionados con las reservas mediante JPA
 * @author jreyper
 * @version 1.0.0
 */
@Component
public class ReservaPersistenceAdapter {

    private final ReservaJpaRepository repositorioReservas;
    private final ReservaMapper mapperReserva;

    /**
     * Inicializa el adaptador con las dependencias necesarias
     * para trabajar con la persistencia de reservas
     * @param repositorioReservas repositorio encargado de las operaciones JPA
     * @param mapperReserva conversor entre entidades y objetos de dominio
     */
    public ReservaPersistenceAdapter(
            ReservaJpaRepository repositorioReservas,
            ReservaMapper mapperReserva) {
        this.repositorioReservas = repositorioReservas;
        this.mapperReserva = mapperReserva;
    }

    /**
     * Recupera todas las reservas almacenadas
     * @return colección de reservas en formato de dominio
     */
    public List<Reserva> findAll() {
        return repositorioReservas.findAll()
            .stream()
            .map(mapperReserva::toDomain)
            .toList();
    }

    /**
     * Busca una reserva utilizando su identificador
     * @param id identificador de la reserva
     * @return reserva encontrada si existe
     */
    public Optional<Reserva> findById(Long id) {
        return repositorioReservas.findById(id)
                .map(mapperReserva::toDomain);
    }

    /**
     * Almacena una reserva en la base de datos
     * @param reserva reserva que se desea guardar
     * @return reserva persistida
     */
    public Reserva save(Reserva reserva) {

        ReservaJpaEntity entidad = mapperReserva.toEntity(reserva);

        ReservaJpaEntity entidadGuardada =
                repositorioReservas.save(entidad);
        return mapperReserva.toDomain(entidadGuardada);
    }

    /**
     * Comprueba si existe una reserva asociada al identificador indicado
     * @param id identificador a verificar
     * @return true si existe un registro, false en caso contrario
     */
    public boolean existsById(Long id) {
        return repositorioReservas.existsById(id);
    }

    /**
     * Elimina una reserva a partir de su identificador
     * @param id identificador de la reserva
     */
    public void deleteById(Long id) {
        repositorioReservas.deleteById(id);
    }
}