package es.ies.puerto.centroplus.adapters.in.controlador;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import es.ies.puerto.centroplus.adapters.in.api.usuario.UsuarioRequest;
import es.ies.puerto.centroplus.adapters.in.api.usuario.UsuarioResponse;
import es.ies.puerto.centroplus.business.ports.UsuarioServicePort;
import es.ies.puerto.centroplus.domain.model.Usuario;
/**
 * Verificación de las funcionalidades del controlador de usuarios
 * @author jreyper
 * @version 1.0.0
 */
class UsuarioControllerTest {
    private UsuarioServicePort usuarioServicePort;
    private UsuarioController usuarioController;
    /**
     * Inicializa los recursos requeridos para cada prueba
     */
    @BeforeEach
    void setUp() {
        usuarioServicePort = mock(UsuarioServicePort.class);
        usuarioController = new UsuarioController(usuarioServicePort);
    }
    /**
     * Comprueba la recuperación de todos los usuarios registrados
     */
    @Test
    void obtenerUsuariosDebeDevolverLista() {
        Usuario usuario = new Usuario(1L, "Juan Pérez", "12345678A", "juan@gmail.com", "666555444", "USER");
        when(usuarioServicePort.findAll()).thenReturn(List.of(usuario));
        List<UsuarioResponse> resultado = usuarioController.listarUsuarios();
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Juan Pérez", resultado.get(0).getNombre());
        verify(usuarioServicePort, times(1)).findAll();
    }
    /**
     * Verifica la consulta de un usuario existente
     */
    @Test
    void obtenerUsuarioDebeDevolverUsuarioSiExiste() {
        Usuario usuario = new Usuario(1L, "Juan Pérez", "12345678A", "juan@gmail.com", "666555444", "USER");
        when(usuarioServicePort.findById(1L)).thenReturn(Optional.of(usuario));
        ResponseEntity<UsuarioResponse> resultado = usuarioController.buscarUsuario(1L);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals("Juan Pérez", resultado.getBody().getNombre());
        verify(usuarioServicePort, times(1)).findById(1L);
    }
    /**
     * Comprueba el registro correcto de un nuevo usuario
     */
    @Test
    void saveDebeGuardarUsuario() {
        UsuarioRequest request = new UsuarioRequest();
        request.setNombre("Juan Pérez");
        Usuario usuarioGuardada = new Usuario(1L, "Juan Pérez", "12345678A", "juan@gmail.com", "666555444", "USER");
        when(usuarioServicePort.save(any(Usuario.class))).thenReturn(usuarioGuardada);
        ResponseEntity<UsuarioResponse> resultado = usuarioController.crearUsuario(request);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals("Juan Pérez", resultado.getBody().getNombre());
        verify(usuarioServicePort, times(1)).save(any(Usuario.class));
    }
    /**
     * Verifica la eliminación de un usuario existente
     */
    @Test
    void deleteDebeEliminarUsuarioSiExiste() {
        when(usuarioServicePort.delete(1L)).thenReturn(true);
        ResponseEntity<Void> resultado = usuarioController.eliminarUsuario(1L);
        assertEquals(HttpStatus.NO_CONTENT, resultado.getStatusCode());
        verify(usuarioServicePort, times(1)).delete(1L);
    }
}