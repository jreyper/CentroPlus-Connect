package es.ies.puerto.centroplus.adapters.out.persistencia.reserva;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interfaz encargada de proporcionar las operaciones de acceso
 * a datos para la entidad ReservaJpaEntity.
 *
 * @author jreyper
 * @version 1.0.0
 */
public interface ReservaJpaRepository extends JpaRepository<ReservaJpaEntity, Long> {}