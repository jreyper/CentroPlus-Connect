package es.ies.puerto.repositories;
import es.ies.puerto.modelos.Incidencias;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase IncidenciasRepoTest
 */
class IncidenciasRepositoryTest {

    private IncidenciaRepository repository;

    @BeforeEach
    void beforeEach() {
        repository = new IncidenciaRepository();
    }

    @Test
    void findAllTest() {

        List<Incidencias> lista = repository.findAll();

        assertNotNull(lista);
    }

    @Test
    void findByIdExistenteTest() {

        Incidencias incidencia = repository.findByID(1);

        assertNotNull(incidencia);
    }

    @Test
    void findByIdNoExistenteTest() {

        assertNull(repository.findByID(99999));
    }

    @Test
    void incidenciasPorIdUsuarioTest() {

        List<Incidencias> lista = repository.incidenciasPorIdUsuario(1);

        assertNotNull(lista);
    }

    @Test
    void saveUpdateDeleteTest() {

        Incidencias incidencia = new Incidencias(
                999,
                1,
                "TEST",
                "TEST",
                new Date(),
                "ABIERTA");

        boolean save = repository.save(incidencia);

        assertTrue(save);

        incidencia.setEstado("CERRADA");

        boolean update = repository.update(incidencia);

        assertTrue(update);

        boolean delete = repository.delete(999);

        assertTrue(delete);
    }

    @Test
    void incidenciasPorIdUsuarioSinResultadosTest() {

        List<Incidencias> lista = repository.incidenciasPorIdUsuario(99999);

        assertNotNull(lista);
    }
}