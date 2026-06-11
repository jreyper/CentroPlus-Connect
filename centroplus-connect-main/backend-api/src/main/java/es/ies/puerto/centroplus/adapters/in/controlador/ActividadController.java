package es.ies.puerto.centroplus.adapters.in.controlador;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import es.ies.puerto.centroplus.adapters.in.api.actividad.ActividadRequest;
import es.ies.puerto.centroplus.adapters.in.api.actividad.ActividadResponse;
import es.ies.puerto.centroplus.business.ports.ActividadServicePort;
import es.ies.puerto.centroplus.domain.model.Actividad;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Componente REST encargado de exponer los servicios relacionados
 * con la administración de actividades.
 * @author jreyper
 * @version 1.0.0
 */
@Tag(name = "Actividades", description = "Gestión de actividades")
@RestController
@RequestMapping("/api/v1/actividades")
public class ActividadController {

    private final ActividadServicePort servicioActividades;

    /**
     * Inicializa el controlador inyectando el servicio de gestión
     * @param servicioActividades acceso a la lógica de negocio de actividades
     */
    public ActividadController(ActividadServicePort servicioActividades) {
        this.servicioActividades = servicioActividades;
    }

    /**
     * Recupera el catálogo completo de actividades registradas
     * @return colección de actividades disponibles
     */
    @GetMapping
    public List<ActividadResponse> listarActividades() {
        return servicioActividades.findAll()
            .stream()
            .map(this::convertirRespuesta)
            .toList();
    }

    /**
     * Localiza una actividad concreta mediante su identificador
     * @param id clave identificativa de la actividad
     * @return información asociada a la actividad solicitada
     */
    @GetMapping("/{id}")
    public ResponseEntity<ActividadResponse> buscarActividad(@PathVariable Long id) {
        return servicioActividades.findById(id)
                .map(actividad -> ResponseEntity.ok(convertirRespuesta(actividad)))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Inserta una nueva actividad en el sistema
     * @param datos información recibida desde la petición
     * @return actividad almacenada tras el registro
     */
    @PostMapping
    public ResponseEntity<ActividadResponse> crearActividad(@RequestBody ActividadRequest datos) {
        Actividad nuevaActividad = convertirEntidad(datos);
        Actividad registroGuardado = servicioActividades.save(nuevaActividad);

        return ResponseEntity.ok(convertirRespuesta(registroGuardado));
    }

    /**
     * Aplica modificaciones sobre una actividad existente
     * @param id identificador del registro a modificar
     * @param datos nuevos valores recibidos
     * @return actividad resultante después de la actualización
     */
    @PatchMapping("/{id}")
    public ResponseEntity<ActividadResponse> modificarActividad(
            @PathVariable Long id,
            @RequestBody ActividadRequest datos) {

        Actividad actividadActualizada = convertirEntidad(datos);

        return servicioActividades.update(id, actividadActualizada)
                .map(resultado -> ResponseEntity.ok(convertirRespuesta(resultado)))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Suprime una actividad almacenada
     * @param id identificador del elemento a eliminar
     * @return respuesta vacía cuando la operación finaliza correctamente
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarActividad(@PathVariable Long id) {

        boolean operacionRealizada = servicioActividades.delete(id);

        if (!operacionRealizada) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    /**
     * Genera una entidad de dominio a partir de los datos recibidos por la API
     * @param datos información introducida por el cliente
     * @return instancia de Actividad preparada para procesarse
     */
    private Actividad convertirEntidad(ActividadRequest datos) {
        return new Actividad(
            null,
            datos.getNombre(),
            datos.getTipoActividad(),
            datos.getDuracion(),
            datos.getPrecio(),
            datos.getPlazasMaximas(),
            datos.getPlazasOcupadas()
        );
    }

    /**
     * Construye el objeto de salida utilizado en las respuestas HTTP
     * @param actividad entidad recuperada desde negocio
     * @return representación preparada para enviar al cliente
     */
    private ActividadResponse convertirRespuesta(Actividad actividad) {
        return new ActividadResponse(
            actividad.getId(),
            actividad.getNombre(),
            actividad.getTipoActividad(),
            actividad.getDuracion(),
            actividad.getPrecio(),
            actividad.getPlazasMaximas(),
            actividad.getPlazasOcupadas(),
            actividad.getPlazasDisponibles()
        );
    }
}