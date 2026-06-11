package es.ies.puerto.centroplus.adapters.mapper;

import es.ies.puerto.centroplus.adapters.out.persistencia.reserva.ReservaJpaEntity;
import es.ies.puerto.centroplus.domain.model.Reserva;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-11T23:30:06+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.19 (Ubuntu)"
)
@Component
public class ReservaMapperImpl implements ReservaMapper {

    @Override
    public Reserva toDomain(ReservaJpaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Reserva reserva = new Reserva();

        reserva.setId( entity.getId() );
        reserva.setIdUsuario( entity.getIdUsuario() );
        reserva.setIdActividad( entity.getIdActividad() );
        reserva.setFecha( entity.getFecha() );
        reserva.setEstado( entity.getEstado() );

        return reserva;
    }

    @Override
    public ReservaJpaEntity toEntity(Reserva reserva) {
        if ( reserva == null ) {
            return null;
        }

        ReservaJpaEntity reservaJpaEntity = new ReservaJpaEntity();

        reservaJpaEntity.setId( reserva.getId() );
        reservaJpaEntity.setIdUsuario( reserva.getIdUsuario() );
        reservaJpaEntity.setIdActividad( reserva.getIdActividad() );
        reservaJpaEntity.setFecha( reserva.getFecha() );
        reservaJpaEntity.setEstado( reserva.getEstado() );

        return reservaJpaEntity;
    }
}
