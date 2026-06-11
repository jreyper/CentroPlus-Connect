package es.ies.puerto.services;
import es.ies.puerto.modelos.Usuarios;
import es.ies.puerto.repositories.interfaces.IUsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase UsuarioServiceTest
 */
public class UsuarioServiceTest {

    private IUsuarioRepository repository;
    private UsuarioService service;

    @BeforeEach
    void beforeEach() {
        repository = mock(IUsuarioRepository.class);
        service = new UsuarioService(repository);
    }

    private Usuarios crearUsuarioValido() {
        return new Usuarios(
                1,
                "Juan",
                "12345678A",
                "juan@test.com",
                "666555444",
                "ALUMNO");
    }

    @Test
    void findAllTest() {
        when(repository.findAll())
                .thenReturn(List.of(crearUsuarioValido()));

        assertEquals(1, service.findAll().size());
    }

    @Test
    void findByIdOkTest() {
        Usuarios usuario = crearUsuarioValido();

        when(repository.findByID(1))
                .thenReturn(usuario);

        assertEquals(usuario, service.findByID(1));
    }

    @Test
    void findByIdErrorTest() {
        assertNull(service.findByID(null));
        assertNull(service.findByID(0));
    }

    @Test
    void saveOkTest() {
        Usuarios usuario = crearUsuarioValido();

        when(repository.save(usuario))
                .thenReturn(true);

        assertTrue(service.save(usuario));
    }

    @Test
    void saveErrorTest() {
        assertFalse(service.save(null));
    }

    @Test
    void updateOkTest() {
        Usuarios usuario = crearUsuarioValido();

        when(repository.update(usuario))
                .thenReturn(true);

        assertTrue(service.update(usuario));
    }

    @Test
    void updateErrorTest() {
        assertFalse(service.update(null));
    }

    @Test
    void deleteOkTest() {
        Usuarios usuario = crearUsuarioValido();

        when(repository.delete(usuario))
                .thenReturn(true);

        assertTrue(service.delete(usuario));
    }

    @Test
    void deleteErrorTest() {
        assertFalse(service.delete(null));
    }
}