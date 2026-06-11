package es.ies.puerto.centroplus.business.services;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import es.ies.puerto.centroplus.adapters.out.persistencia.actividad.ActividadPersistenceAdapter;
import es.ies.puerto.centroplus.business.ports.ActividadServicePort;
import es.ies.puerto.centroplus.domain.model.Actividad;
/**
 * Servicio encargado de gestionar la lógica de negocio relacionada con las actividades
 * @author jreyper
 * @version 1.0.0
 */
@Service
public class ActividadService implements ActividadServicePort {
    private final ActividadPersistenceAdapter adaptadorActividades;
    /**
     * Crea una instancia del servicio recibiendo el adaptador de persistencia.
     * @param adaptadorActividades componente de acceso a datos
     */
    public ActividadService(ActividadPersistenceAdapter adaptadorActividades) {
        this.adaptadorActividades = adaptadorActividades;
    }
    @Override
    public List<Actividad> findAll() {
        return adaptadorActividades.findAll();
    }
    @Override
    public Optional<Actividad> findById(Long id) {
        return adaptadorActividades.findById(id);
    }
    @Override
    public Actividad save(Actividad actividad) {
        return adaptadorActividades.save(actividad);
    }
    @Override
    public Optional<Actividad> update(Long id, Actividad actividad) {
        return adaptadorActividades.findById(id).map(registro -> {
            actividad.setId(id);
            return adaptadorActividades.save(actividad);
        });
    }
    @Override
    public boolean delete(Long id) {
        if (!adaptadorActividades.existsById(id)) {
            return false;
        }
        adaptadorActividades.deleteById(id);
        return true;
    }
}