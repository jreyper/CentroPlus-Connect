package es.ies.puerto.centroplus.adapters.out.persistencia.actividad;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import es.ies.puerto.centroplus.adapters.mapper.ActividadMapper;
import es.ies.puerto.centroplus.domain.model.Actividad;

/**
 * Adaptador encargado de gestionar el acceso a los datos de las
 * actividades utilizando persistencia JPA
 * @author jreyper
 * @version 1.0.0
 */
@Component
public class ActividadPersistenceAdapter {

    private final ActividadJpaRepository repositorioActividades;
    private final ActividadMapper mapperActividad;

    /**
     * Constructor que recibe las dependencias necesarias para trabajar
     * con las actividades almacenadas
     * @param repositorioActividades repositorio JPA de actividades
     * @param mapperActividad conversor entre entidades y dominio
     */
    public ActividadPersistenceAdapter(
            ActividadJpaRepository repositorioActividades,
            ActividadMapper mapperActividad) {

        this.repositorioActividades = repositorioActividades;
        this.mapperActividad = mapperActividad;
    }

    /**
     * Recupera todas las actividades registradas en la base de datos
     * @return colección de actividades en formato de dominio
     */
    public List<Actividad> findAll() {
        return repositorioActividades.findAll()
                .stream()
                .map(mapperActividad::convertirADominio)
                .toList();
    }

    /**
     * Busca una actividad utilizando su identificador
     * @param id identificador de la actividad
     * @return actividad encontrada si existe
     */
    public Optional<Actividad> findById(Long id) {
        return repositorioActividades.findById(id)
                .map(mapperActividad::convertirADominio);
    }

    /**
     * Almacena una actividad en la base de datos
     * @param actividad objeto de dominio a guardar
     * @return actividad persistida
     */
    public Actividad save(Actividad actividad) {

        ActividadJpaEntity entidad = mapperActividad.convertirAEntidad(actividad);

        ActividadJpaEntity entidadGuardada =
                repositorioActividades.save(entidad);
        return mapperActividad.convertirADominio(entidadGuardada);
    }

    /**
     * Comprueba si existe una actividad asociada al identificador indicado
     * @param id identificador a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existsById(Long id) {
        return repositorioActividades.existsById(id);
    }

    /**
     * Elimina una actividad utilizando su identificador
     * @param id identificador de la actividad
     */
    public void deleteById(Long id) {
        repositorioActividades.deleteById(id);
    }
}