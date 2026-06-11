package es.ies.puerto.repositories;
import es.ies.puerto.modelos.Usuarios;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase UsuarioRepositoryTest
 */
public class UsuarioRepositoryTest {

    private UsuarioRepository repository;

    @BeforeEach
    void beforeEach() {
        repository = new UsuarioRepository();
    }

    @Test
    void findAllTest() {
        List<Usuarios> usuarios = repository.findAll();

        assertNotNull(usuarios);
    }

    @Test
    void findByIdExistenteTest() {
        Usuarios usuario = repository.findByID(1);

        assertNotNull(usuario);
    }

    @Test
    void findByIdNoExistenteTest() {
        assertNull(repository.findByID(99999));
    }

    @Test
    void updateTest() {
        Usuarios usuario = new Usuarios(
                999,
                "MODIFICADO",
                "12345678A",
                "test@test.com",
                "666555444",
                "ALUMNO");
        assertTrue(repository.update(usuario));
    }

    @Test
    void saveErrorTest() {

        Usuarios usuario = new Usuarios();

        assertFalse(repository.save(usuario));
    }

    @Test
    void updateErrorTest() {

        Usuarios usuario = new Usuarios();

        assertFalse(repository.update(usuario));
    }

    @Test
    void deleteErrorTest() {

        Usuarios usuario = new Usuarios();

        assertFalse(repository.delete(usuario));
    }
}