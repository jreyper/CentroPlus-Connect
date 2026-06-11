package es.ies.puerto.centroplus.adapters.mapper;
import org.mapstruct.Mapper;
import es.ies.puerto.centroplus.adapters.out.persistencia.actividad.ActividadJpaEntity;
import es.ies.puerto.centroplus.domain.model.Actividad;

/**
 * Interfaz encargada de realizar la conversión entre la entidad
 * de persistencia y el modelo de dominio de Actividad
 * @author jreyper
 * @version 1.0.0
 */
@Mapper(componentModel = "spring")
public interface ActividadMapper {

    /**
     * Transforma una entidad JPA en un objeto de dominio
     * @param entidad registro procedente de la base de datos
     * @return objeto de dominio Actividad
     */
    Actividad convertirADominio(ActividadJpaEntity entidad);

    /**
     * Convierte un objeto de dominio en una entidad de persistencia
     * @param actividad información de la actividad
     * @return entidad preparada para almacenarse
     */
    ActividadJpaEntity convertirAEntidad(Actividad actividad);
}