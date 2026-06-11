package es.ies.puerto.centroplus.adapters.mapper;
import org.mapstruct.Mapper;
import es.ies.puerto.centroplus.adapters.out.persistencia.incidencia.IncidenciaJpaEntity;
import es.ies.puerto.centroplus.domain.model.Incidencia;

/**
 * Interfaz responsable de transformar objetos entre la capa
 * de persistencia y el modelo de dominio de incidencias
 * @author jreyper
 * @version 1.0.0
 */
@Mapper(componentModel = "spring")
public interface IncidenciaMapper {

    /**
     * Convierte una entidad almacenada en base de datos en un objeto de dominio
     * @param entity entidad recuperada desde persistencia
     * @return instancia del modelo Incidencia
     */
    Incidencia toDomain(IncidenciaJpaEntity entity);

    /**
     * Genera una entidad de persistencia a partir
     * de un objeto de dominio
     * @param incidencia información de la incidencia
     * @return entidad preparada para almacenamiento
     */
    IncidenciaJpaEntity toEntity(Incidencia incidencia);
}