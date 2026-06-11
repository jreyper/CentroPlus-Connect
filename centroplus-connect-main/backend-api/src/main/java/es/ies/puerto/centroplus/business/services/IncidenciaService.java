package es.ies.puerto.centroplus.business.services;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import es.ies.puerto.centroplus.adapters.out.persistencia.incidencia.IncidenciaPersistenceAdapter;
import es.ies.puerto.centroplus.business.ports.IncidenciaServicePort;
import es.ies.puerto.centroplus.domain.model.Incidencia;
/**
 * Servicio encargado de gestionar las operaciones de negocio relacionadas con las incidencias
 * @author jreyper
 * @version 1.0.0
 */
@Service
public class IncidenciaService implements IncidenciaServicePort {
    private final IncidenciaPersistenceAdapter adaptadorIncidencias;
    /**
     * Inicializa el servicio con el adaptador de persistencia correspondiente.
     * @param adaptadorIncidencias componente de acceso a datos
     */
    public IncidenciaService(IncidenciaPersistenceAdapter adaptadorIncidencias) {
        this.adaptadorIncidencias = adaptadorIncidencias;
    }
    @Override
    public List<Incidencia> findAll() {
        return adaptadorIncidencias.findAll();
    }
    @Override
    public Optional<Incidencia> findById(Long id) {
        return adaptadorIncidencias.findById(id);
    }
    @Override
    public Incidencia save(Incidencia incidencia) {
        return adaptadorIncidencias.save(incidencia);
    }
    @Override
    public Optional<Incidencia> update(Long id, Incidencia incidencia) {
        Optional<Incidencia> incidenciaLocalizada = adaptadorIncidencias.findById(id);
        if (incidenciaLocalizada.isEmpty()) {
            return Optional.empty();
        }
        incidencia.setId(id);
        Incidencia incidenciaGuardada = adaptadorIncidencias.save(incidencia);
        return Optional.of(incidenciaGuardada);
    }
    @Override
    public boolean delete(Long id) {
        if (!adaptadorIncidencias.existsById(id)) {
            return false;
        }
        adaptadorIncidencias.deleteById(id);
        return true;
    }
}