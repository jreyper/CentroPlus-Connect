package es.ies.puerto.centroplus.adapters.in.controlador;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import es.ies.puerto.centroplus.adapters.in.api.incidencia.IncidenciaRequest;
import es.ies.puerto.centroplus.adapters.in.api.incidencia.IncidenciaResponse;
import es.ies.puerto.centroplus.business.ports.IncidenciaServicePort;
import es.ies.puerto.centroplus.domain.model.Incidencia;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Controlador encargado de gestionar las operaciones relacionadas
 * con las incidencias registradas en la aplicación
 * @author jreyper
 * @version 1.0.0
 */
@Tag(name = "Incidencias", description = "Gestión de incidencias")
@RestController
@RequestMapping("/api/v1/incidencias")
public class IncidenciaController {

    private final IncidenciaServicePort servicioIncidencias;

    /**
     * Inicializa el controlador con el servicio responsable de las incidencias
     * @param servicioIncidencias acceso a la lógica de negocio
     */
    public IncidenciaController(IncidenciaServicePort servicioIncidencias) {
        this.servicioIncidencias = servicioIncidencias;
    }

    /**
     * Recupera todas las incidencias almacenadas
     * @return listado completo de incidencias
     */
    @GetMapping
    public List<IncidenciaResponse> listarIncidencias() {
        return servicioIncidencias.findAll()
            .stream()
            .map(this::convertirRespuesta)
            .toList();
    }

    /**
     * Busca una incidencia utilizando su identificador
     * @param id identificador de la incidencia
     * @return datos de la incidencia si existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<IncidenciaResponse> buscarIncidencia(@PathVariable Long id) {
        return servicioIncidencias.findById(id)
                .map(incidencia -> ResponseEntity.ok(convertirRespuesta(incidencia)))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Registra una nueva incidencia en el sistema
     * @param datos información recibida desde la petición
     * @return incidencia almacenada
     */
    @PostMapping
    public ResponseEntity<IncidenciaResponse> crearIncidencia(
            @RequestBody IncidenciaRequest datos) {

        Incidencia nuevaIncidencia = convertirEntidad(datos);
        Incidencia incidenciaGuardada = servicioIncidencias.save(nuevaIncidencia);

        return ResponseEntity.ok(convertirRespuesta(incidenciaGuardada));
    }

    /**
     * Realiza cambios sobre una incidencia existente
     * @param id identificador del registro a modificar
     * @param datos nuevos valores para la incidencia
     * @return incidencia actualizada si existe
     */
    @PatchMapping("/{id}")
    public ResponseEntity<IncidenciaResponse> modificarIncidencia(
            @PathVariable Long id,
            @RequestBody IncidenciaRequest datos) {

        Incidencia incidenciaActualizada = convertirEntidad(datos);

        return servicioIncidencias.update(id, incidenciaActualizada)
                .map(resultado -> ResponseEntity.ok(convertirRespuesta(resultado)))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Elimina una incidencia utilizando su identificador
     * @param id identificador de la incidencia
     * @return respuesta vacía cuando la operación finaliza correctamente
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarIncidencia(@PathVariable Long id) {

        boolean operacionRealizada = servicioIncidencias.delete(id);

        if (!operacionRealizada) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    /**
     * Genera una entidad de dominio a partir de los datos recibidos
     * @param datos contenido enviado por el cliente
     * @return objeto Incidencia listo para procesarse
     */
    private Incidencia convertirEntidad(IncidenciaRequest datos) {
        return new Incidencia(
            null,
            datos.getIdUsuario(),
            datos.getAsunto(),
            datos.getDescripcion(),
            datos.getFecha(),
            datos.getEstado()
        );
    }

    /**
     * Transforma una entidad de dominio en un objeto de respuesta
     * @param incidencia entidad obtenida desde negocio
     * @return representación preparada para la API
     */
    private IncidenciaResponse convertirRespuesta(Incidencia incidencia) {
        return new IncidenciaResponse(
            incidencia.getId(),
            incidencia.getIdUsuario(),
            incidencia.getAsunto(),
            incidencia.getDescripcion(),
            incidencia.getFecha(),
            incidencia.getEstado()
        );
    }
}