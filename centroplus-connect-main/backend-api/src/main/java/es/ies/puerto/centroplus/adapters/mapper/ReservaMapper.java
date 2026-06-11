package es.ies.puerto.centroplus.adapters.mapper;
import org.mapstruct.Mapper;
import es.ies.puerto.centroplus.adapters.out.persistencia.reserva.ReservaJpaEntity;
import es.ies.puerto.centroplus.domain.model.Reserva;

/**
 * Interfaz encargada de realizar las conversiones entre las entidades
 * de persistencia y los objetos de dominio relacionados con las reservas
 * @author jreyper
 * @version 1.0.0
 */
@Mapper(componentModel = "spring")
public interface ReservaMapper {

    /**
     * Transforma una entidad procedente de la base de datos en un objeto 
     * de dominio Reserva
     * @param entity entidad obtenida desde persistencia
     * @return instancia del modelo Reserva
     */
    Reserva toDomain(ReservaJpaEntity entity);

    /**
     * Convierte un objeto de dominio en una entidad preparada para ser
     * almacenada en la base de datos
     * @param reserva información de la reserva
     * @return entidad de persistencia correspondiente
     */
    ReservaJpaEntity toEntity(Reserva reserva);
}