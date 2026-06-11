package es.ies.puerto.centroplus.adapters.in.controlador;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import es.ies.puerto.centroplus.adapters.in.api.usuario.UsuarioRequest;
import es.ies.puerto.centroplus.adapters.in.api.usuario.UsuarioResponse;
import es.ies.puerto.centroplus.business.ports.UsuarioServicePort;
import es.ies.puerto.centroplus.domain.model.Usuario;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Controlador REST encargado de administrar las operaciones
 * relacionadas con los usuarios de la aplicación
 * @author jreyper
 * @version 1.0.0
 */
@Tag(name = "Usuarios", description = "Gestión de usuarios")
@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private final UsuarioServicePort servicioUsuarios;

    /**
     * Crea el controlador utilizando el servicio encargado de la gestión de usuarios
     * @param servicioUsuarios servicio de acceso a la lógica de negocio
     */
    public UsuarioController(UsuarioServicePort servicioUsuarios) {
        this.servicioUsuarios = servicioUsuarios;
    }

    /**
     * Recupera todos los usuarios registrados en el sistema
     * @return lista con la información de los usuarios
     */
    @GetMapping
    public List<UsuarioResponse> listarUsuarios() {
        return servicioUsuarios.findAll()
            .stream()
            .map(this::convertirRespuesta)
            .toList();
    }

    /**
     * Busca un usuario utilizando su identificador
     * @param id identificador del usuario
     * @return datos del usuario si existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscarUsuario(@PathVariable Long id) {
        return servicioUsuarios.findById(id)
            .map(usuario -> ResponseEntity.ok(convertirRespuesta(usuario)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Registra un nuevo usuario en la aplicación
     * @param datos información recibida en la petición
     * @return usuario almacenado correctamente
     */
    @PostMapping
    public ResponseEntity<UsuarioResponse> crearUsuario(
            @RequestBody UsuarioRequest datos) {

        Usuario nuevoUsuario = convertirEntidad(datos);
        Usuario usuarioRegistrado = servicioUsuarios.save(nuevoUsuario);
        return ResponseEntity.ok(convertirRespuesta(usuarioRegistrado));
    }

    /**
     * Actualiza la información de un usuario existente
     * @param id identificador del usuario
     * @param datos valores actualizados
     * @return usuario modificado si se encuentra
     */
    @PatchMapping("/{id}")
    public ResponseEntity<UsuarioResponse> modificarUsuario(
            @PathVariable Long id,
            @RequestBody UsuarioRequest datos) {

        Usuario usuarioModificado = convertirEntidad(datos);

        return servicioUsuarios.update(id, usuarioModificado)
            .map(resultado -> ResponseEntity.ok(convertirRespuesta(resultado)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Elimina un usuario mediante su identificador
     * @param id identificador del usuario
     * @return respuesta vacía cuando la operación se realiza correctamente
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {

        boolean operacionCorrecta = servicioUsuarios.delete(id);

        if (!operacionCorrecta) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    /**
     * Convierte los datos recibidos desde la API en una entidad de dominio
     * @param datos información proporcionada por el cliente
     * @return objeto Usuario preparado para ser procesado
     */
    private Usuario convertirEntidad(UsuarioRequest datos) {
        return new Usuario(
            null,
            datos.getNombre(),
            datos.getDni(),
            datos.getEmail(),
            datos.getTelefono(),
            datos.getTipoUsuario()
        );
    }

    /**
     * Genera el objeto de respuesta a partir de una entidad de usuario
     * @param usuario entidad obtenida desde la capa de negocio
     * @return representación preparada para devolver al cliente
     */
    private UsuarioResponse convertirRespuesta(Usuario usuario) {
        return new UsuarioResponse(
            usuario.getId(),
            usuario.getNombre(),
            usuario.getDni(),
            usuario.getEmail(),
            usuario.getTelefono(),
            usuario.getTipoUsuario()
        );
    }
}