package es.ies.puerto.centroplus.adapters.mapper;

import es.ies.puerto.centroplus.adapters.out.persistencia.incidencia.IncidenciaJpaEntity;
import es.ies.puerto.centroplus.domain.model.Incidencia;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-11T23:30:05+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.19 (Ubuntu)"
)
@Component
public class IncidenciaMapperImpl implements IncidenciaMapper {

    @Override
    public Incidencia toDomain(IncidenciaJpaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Incidencia incidencia = new Incidencia();

        incidencia.setId( entity.getId() );
        incidencia.setIdUsuario( entity.getIdUsuario() );
        incidencia.setAsunto( entity.getAsunto() );
        incidencia.setDescripcion( entity.getDescripcion() );
        incidencia.setFecha( entity.getFecha() );
        incidencia.setEstado( entity.getEstado() );

        return incidencia;
    }

    @Override
    public IncidenciaJpaEntity toEntity(Incidencia incidencia) {
        if ( incidencia == null ) {
            return null;
        }

        IncidenciaJpaEntity incidenciaJpaEntity = new IncidenciaJpaEntity();

        incidenciaJpaEntity.setId( incidencia.getId() );
        incidenciaJpaEntity.setIdUsuario( incidencia.getIdUsuario() );
        incidenciaJpaEntity.setAsunto( incidencia.getAsunto() );
        incidenciaJpaEntity.setDescripcion( incidencia.getDescripcion() );
        incidenciaJpaEntity.setFecha( incidencia.getFecha() );
        incidenciaJpaEntity.setEstado( incidencia.getEstado() );

        return incidenciaJpaEntity;
    }
}
