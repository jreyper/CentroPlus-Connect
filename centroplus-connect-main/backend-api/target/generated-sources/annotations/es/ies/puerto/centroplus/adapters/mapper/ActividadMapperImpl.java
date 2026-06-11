package es.ies.puerto.centroplus.adapters.mapper;

import es.ies.puerto.centroplus.adapters.out.persistencia.actividad.ActividadJpaEntity;
import es.ies.puerto.centroplus.domain.model.Actividad;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-11T23:30:05+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.19 (Ubuntu)"
)
@Component
public class ActividadMapperImpl implements ActividadMapper {

    @Override
    public Actividad convertirADominio(ActividadJpaEntity entidad) {
        if ( entidad == null ) {
            return null;
        }

        Actividad actividad = new Actividad();

        actividad.setId( entidad.getId() );
        actividad.setNombre( entidad.getNombre() );
        actividad.setTipoActividad( entidad.getTipoActividad() );
        actividad.setDuracion( entidad.getDuracion() );
        actividad.setPrecio( entidad.getPrecio() );
        actividad.setPlazasMaximas( entidad.getPlazasMaximas() );
        actividad.setPlazasOcupadas( entidad.getPlazasOcupadas() );

        return actividad;
    }

    @Override
    public ActividadJpaEntity convertirAEntidad(Actividad actividad) {
        if ( actividad == null ) {
            return null;
        }

        ActividadJpaEntity actividadJpaEntity = new ActividadJpaEntity();

        actividadJpaEntity.setId( actividad.getId() );
        actividadJpaEntity.setNombre( actividad.getNombre() );
        actividadJpaEntity.setTipoActividad( actividad.getTipoActividad() );
        actividadJpaEntity.setDuracion( actividad.getDuracion() );
        actividadJpaEntity.setPrecio( actividad.getPrecio() );
        actividadJpaEntity.setPlazasMaximas( actividad.getPlazasMaximas() );
        actividadJpaEntity.setPlazasOcupadas( actividad.getPlazasOcupadas() );

        return actividadJpaEntity;
    }
}
