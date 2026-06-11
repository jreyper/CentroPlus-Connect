package es.ies.puerto.centroplus.business.services;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import es.ies.puerto.centroplus.adapters.out.persistencia.usuario.UsuarioPersistenceAdapter;
import es.ies.puerto.centroplus.domain.model.Usuario;
/**
 * Verificación de las operaciones disponibles en el servicio de usuarios
 * @author jreyper
 * @version 1.0.0
 */
class UsuarioServiceTest {
    private UsuarioPersistenceAdapter usuarioPersistenceAdapter;
    private UsuarioService usuarioService;
    /**
     * Inicializa los componentes requeridos para cada prueba
     */
    @BeforeEach
    void setUp() {
        usuarioPersistenceAdapter = mock(UsuarioPersistenceAdapter.class);
        usuarioService = new UsuarioService(usuarioPersistenceAdapter);
    }
    /**
     * Comprueba la recuperación del listado de usuarios
     */
    @Test
    void findAllDebeDevolverUsuarios() {
        Usuario usuario = new Usuario(1L, "Juan Pérez", "12345678A", "juan@gmail.com", "666555444", "USER");
        when(usuarioPersistenceAdapter.findAll()).thenReturn(List.of(usuario));
        List<Usuario> resultado = usuarioService.findAll();
        assertEquals(1, resultado.size());
        assertEquals("Juan Pérez", resultado.get(0).getNombre());
        verify(usuarioPersistenceAdapter, times(1)).findAll();
    }
    /**
     * Verifica la búsqueda de un usuario mediante su identificador
     */
    @Test
    void findByIdDebeDevolverUsuarioSiExiste() {
        Usuario usuario = new Usuario(1L, "Juan Pérez", "12345678A", "juan@gmail.com", "666555444", "USER");
        when(usuarioPersistenceAdapter.findById(1L)).thenReturn(Optional.of(usuario));
        Optional<Usuario> resultado = usuarioService.findById(1L);
        assertTrue(resultado.isPresent());
        assertEquals("Juan Pérez", resultado.get().getNombre());
        verify(usuarioPersistenceAdapter, times(1)).findById(1L);
    }
    /**
     * Comprueba el almacenamiento correcto de un usuario
     */
    @Test
    void saveDebeGuardarUsuario() {
        Usuario usuario = new Usuario(1L, "Juan Pérez", "12345678A", "juan@gmail.com", "666555444", "USER");
        when(usuarioPersistenceAdapter.save(usuario)).thenReturn(usuario);
        Usuario resultado = usuarioService.save(usuario);
        assertNotNull(resultado);
        assertEquals("Juan Pérez", resultado.getNombre());
        verify(usuarioPersistenceAdapter, times(1)).save(usuario);
    }
    /**
     * Verifica la actualización de un usuario existente
     */
    @Test
    void updateDebeActualizarUsuarioSiExiste() {
        Usuario usuario = new Usuario(1L, "Juan Pérez", "12345678A", "juan@gmail.com", "666555444", "USER");
        when(usuarioPersistenceAdapter.findById(1L)).thenReturn(Optional.of(usuario));
        when(usuarioPersistenceAdapter.save(usuario)).thenReturn(usuario);
        Optional<Usuario> resultado = usuarioService.update(1L, usuario);
        assertTrue(resultado.isPresent());
        assertEquals("Juan Pérez", resultado.get().getNombre());
        verify(usuarioPersistenceAdapter, times(1)).findById(1L);
        verify(usuarioPersistenceAdapter, times(1)).save(usuario);
    }
    /**
     * Comprueba la eliminación de un usuario existente
     */
    @Test
    void deleteDebeDevolverTrueSiExiste() {
        when(usuarioPersistenceAdapter.existsById(1L)).thenReturn(true);
        boolean resultado = usuarioService.delete(1L);
        assertTrue(resultado);
        verify(usuarioPersistenceAdapter, times(1)).existsById(1L);
        verify(usuarioPersistenceAdapter, times(1)).delete(1L);
    }
    /**
     * Verifica la respuesta cuando el usuario no existe
     */
    @Test
    void deleteDebeDevolverFalseSiNoExiste() {
        when(usuarioPersistenceAdapter.existsById(99L)).thenReturn(false);
        boolean resultado = usuarioService.delete(99L);
        assertFalse(resultado);
        verify(usuarioPersistenceAdapter, times(1)).existsById(99L);
        verify(usuarioPersistenceAdapter, never()).delete(99L);
    }
}