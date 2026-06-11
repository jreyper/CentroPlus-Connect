package es.ies.puerto.centroplus.adapters.in.controlador;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import es.ies.puerto.centroplus.adapters.in.api.reserva.ReservaRequest;
import es.ies.puerto.centroplus.adapters.in.api.reserva.ReservaResponse;
import es.ies.puerto.centroplus.business.ports.ReservaServicePort;
import es.ies.puerto.centroplus.domain.model.Reserva;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Controlador REST encargado de gestionar las reservas del sistema
 * @author jreyper
 * @version 1.0.0
 */
@Tag(name = "Reservas", description = "Gestión de reservas")
@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController {

    private final ReservaServicePort servicioReservas;

    /**
     * Crea una instancia del controlador recibiendo el servicio necesario
     * para realizar las operaciones de negocio
     * @param servicioReservas servicio encargado de las reservas
     */
    public ReservaController(ReservaServicePort servicioReservas) {
        this.servicioReservas = servicioReservas;
    }

    /**
     * Recupera todas las reservas almacenadas
     * @return colección de reservas disponibles
     */
    @GetMapping
    public List<ReservaResponse> listarReservas() {
        return servicioReservas.findAll()
            .stream()
            .map(this::convertirRespuesta)
            .toList();
    }

    /**
     * Obtiene los datos de una reserva concreta a partir de su identificador
     * @param id identificador de la reserva
     * @return información de la reserva encontrada
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponse> buscarReserva(@PathVariable Long id) {
        return servicioReservas.findById(id)
            .map(reserva -> ResponseEntity.ok(convertirRespuesta(reserva)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Registra una nueva reserva en la aplicación
     * @param datos información recibida desde la petición
     * @return reserva creada correctamente
     */
    @PostMapping
    public ResponseEntity<ReservaResponse> crearReserva(
            @RequestBody ReservaRequest datos) {

        Reserva nuevaReserva = convertirEntidad(datos);
        Reserva reservaRegistrada = servicioReservas.save(nuevaReserva);

        return ResponseEntity.ok(convertirRespuesta(reservaRegistrada));
    }

    /**
     * Actualiza la información de una reserva existente
     * @param id identificador de la reserva
     * @param datos valores actualizados
     * @return reserva modificada si existe
     */
    @PatchMapping("/{id}")
    public ResponseEntity<ReservaResponse> modificarReserva(
            @PathVariable Long id,
            @RequestBody ReservaRequest datos) {

        Reserva reservaModificada = convertirEntidad(datos);

        return servicioReservas.update(id, reservaModificada)
                .map(resultado -> ResponseEntity.ok(convertirRespuesta(resultado)))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Elimina una reserva utilizando su identificador
     * @param id identificador de la reserva
     * @return respuesta sin contenido cuando la operación finaliza con éxito
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReserva(@PathVariable Long id) {

        boolean operacionCorrecta = servicioReservas.delete(id);

        if (!operacionCorrecta) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    /**
     * Convierte los datos recibidos desde la API en una entidad de dominio
     * @param datos información enviada por el cliente
     * @return objeto Reserva preparado para procesarse
     */
    private Reserva convertirEntidad(ReservaRequest datos) {
        return new Reserva(
            null,
            datos.getIdUsuario(),
            datos.getIdActividad(),
            datos.getFecha(),
            datos.getEstado()
        );
    }

    /**
     * Genera el objeto utilizado como respuesta para el cliente
     * @param reserva entidad obtenida desde la capa de negocio
     * @return representación de salida de la reserva
     */
    private ReservaResponse convertirRespuesta(Reserva reserva) {
        return new ReservaResponse(
            reserva.getId(),
            reserva.getIdUsuario(),
            reserva.getIdActividad(),
            reserva.getFecha(),
            reserva.getEstado()
        );
    }
}