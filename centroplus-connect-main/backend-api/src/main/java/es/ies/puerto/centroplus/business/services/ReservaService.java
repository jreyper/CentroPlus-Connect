package es.ies.puerto.centroplus.business.services;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import es.ies.puerto.centroplus.adapters.out.persistencia.actividad.ActividadPersistenceAdapter;
import es.ies.puerto.centroplus.adapters.out.persistencia.reserva.ReservaPersistenceAdapter;
import es.ies.puerto.centroplus.business.ports.ReservaServicePort;
import es.ies.puerto.centroplus.domain.model.Actividad;
import es.ies.puerto.centroplus.domain.model.Reserva;
/**
 * Servicio encargado de gestionar las operaciones relacionadas con las reservas
 * @author jreyper
 * @version 1.0.0
 */
@Service
public class ReservaService implements ReservaServicePort {
    private final ReservaPersistenceAdapter adaptadorReservas;
    private final ActividadPersistenceAdapter adaptadorActividades;
    /**
     * Inicializa el servicio con los adaptadores necesarios para trabajar con reservas y actividades.
     * @param adaptadorReservas acceso a los datos de reservas
     * @param adaptadorActividades acceso a los datos de actividades
     */
    public ReservaService(ReservaPersistenceAdapter adaptadorReservas, ActividadPersistenceAdapter adaptadorActividades) {
        this.adaptadorReservas = adaptadorReservas;
        this.adaptadorActividades = adaptadorActividades;
    }
    @Override
    public List<Reserva> findAll() {
        return adaptadorReservas.findAll();
    }
    @Override
    public Optional<Reserva> findById(Long id) {
        return adaptadorReservas.findById(id);
    }
    @Override
    public Reserva save(Reserva reserva) {
        Actividad actividad = adaptadorActividades.findById(reserva.getIdActividad())
                .orElseThrow(() -> new IllegalArgumentException("La actividad no existe"));
        if (actividad.getPlazasDisponibles() <= 0) {
            throw new IllegalStateException("No hay plazas disponibles para esta actividad");
        }
        actividad.setPlazasOcupadas(actividad.getPlazasOcupadas() + 1);
        adaptadorActividades.save(actividad);
        if (reserva.getEstado() == null || reserva.getEstado().isBlank()) {
            reserva.setEstado("ACTIVA");
        }
        return adaptadorReservas.save(reserva);
    }
    @Override
    public Optional<Reserva> update(Long id, Reserva reserva) {
        Optional<Reserva> reservaLocalizada = adaptadorReservas.findById(id);
        if (reservaLocalizada.isEmpty()) {
            return Optional.empty();
        }
        reserva.setId(id);
        Reserva reservaGuardada = adaptadorReservas.save(reserva);
        return Optional.of(reservaGuardada);
    }
    @Override
    public boolean delete(Long id) {
        Optional<Reserva> reservaLocalizada = adaptadorReservas.findById(id);
        if (reservaLocalizada.isEmpty()) {
            return false;
        }
        Reserva reserva = reservaLocalizada.get();
        adaptadorActividades.findById(reserva.getIdActividad())
                .ifPresent(actividad -> {
                    if (actividad.getPlazasOcupadas() > 0) {
                        actividad.setPlazasOcupadas(actividad.getPlazasOcupadas() - 1);
                        adaptadorActividades.save(actividad);
                    }
                });
        adaptadorReservas.deleteById(id);
        return true;
    }
}