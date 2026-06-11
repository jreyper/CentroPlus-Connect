package es.ies.puerto.centroplus.adapters.out.persistencia.incidencia;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import es.ies.puerto.centroplus.adapters.mapper.IncidenciaMapper;
import es.ies.puerto.centroplus.domain.model.Incidencia;

/**
 * Componente encargado de gestionar el acceso a los datos
 * relacionados con las incidencias mediante JPA
 * @author jreyper
 * @version 1.0.0
 */
@Component
public class IncidenciaPersistenceAdapter {

    private final IncidenciaJpaRepository repositorioIncidencias;
    private final IncidenciaMapper mapperIncidencia;

    /**
     * Inicializa el adaptador con las dependencias necesarias
     * para trabajar con la persistencia de incidencias
     * @param repositorioIncidencias repositorio de acceso a datos
     * @param mapperIncidencia conversor entre entidades y dominio
     */
    public IncidenciaPersistenceAdapter(
            IncidenciaJpaRepository repositorioIncidencias,
            IncidenciaMapper mapperIncidencia) {
        this.repositorioIncidencias = repositorioIncidencias;
        this.mapperIncidencia = mapperIncidencia;
    }

    /**
     * Recupera todas las incidencias registradas
     * @return lista de incidencias en formato de dominio
     */
    public List<Incidencia> findAll() {
        return repositorioIncidencias.findAll()
            .stream()
            .map(mapperIncidencia::toDomain)
            .toList();
    }

    /**
     * Localiza una incidencia utilizando su identificador
     * @param id identificador de la incidencia
     * @return incidencia encontrada si existe
     */
    public Optional<Incidencia> findById(Long id) {
        return repositorioIncidencias.findById(id)
            .map(mapperIncidencia::toDomain);
    }

    /**
     * Guarda una incidencia en la base de datos
     * @param incidencia objeto que se desea almacenar
     * @return incidencia persistida
     */
    public Incidencia save(Incidencia incidencia) {

        IncidenciaJpaEntity entidad = mapperIncidencia.toEntity(incidencia);

        IncidenciaJpaEntity entidadGuardada =
                repositorioIncidencias.save(entidad);
        return mapperIncidencia.toDomain(entidadGuardada);
    }

    /**
     * Verifica si existe una incidencia asociada al identificador indicado
     * @param id identificador a comprobar
     * @return true cuando existe, false en caso contrario
     */
    public boolean existsById(Long id) {
        return repositorioIncidencias.existsById(id);
    }

    /**
     * Elimina una incidencia utilizando su identificador
     * @param id identificador del registro a eliminar
     */
    public void deleteById(Long id) {
        repositorioIncidencias.deleteById(id);
    }
}