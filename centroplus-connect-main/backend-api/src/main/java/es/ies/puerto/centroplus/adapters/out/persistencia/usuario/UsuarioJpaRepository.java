package es.ies.puerto.centroplus.adapters.out.persistencia.usuario;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio encargado de proporcionar las operaciones de acceso
 * a datos para la entidad UsuarioJpaEntity
 * @author jreyper
 * @version 1.0.0
 */
public interface UsuarioJpaRepository extends JpaRepository<UsuarioJpaEntity, Long> {}