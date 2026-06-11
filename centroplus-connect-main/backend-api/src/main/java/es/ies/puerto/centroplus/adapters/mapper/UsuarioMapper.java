package es.ies.puerto.centroplus.adapters.mapper;
import org.mapstruct.Mapper;
import es.ies.puerto.centroplus.domain.model.Usuario;
import es.ies.puerto.centroplus.adapters.out.persistencia.usuario.UsuarioJpaEntity;

/**
 * Interfaz destinada a realizar la conversión entre los objetos de dominio Usuario
 * y las entidades utilizadas en persistencia
 * @author jreyper
 * @version 1.0.0
 */
@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    /**
     * Convierte una entidad obtenida de la base de datos en un objeto perteneciente
     * al dominio de la aplicación
     * @param entity entidad recuperada desde persistencia
     * @return objeto Usuario correspondiente
     */
    Usuario toDomain(UsuarioJpaEntity entity);

    /**
     * Transforma un objeto de dominio en una entidad preparada para almacenarse
     * en la base de datos
     * @param domain información del usuario en el dominio
     * @return entidad de persistencia equivalente
     */
    UsuarioJpaEntity toEntity(Usuario domain);
}