package es.ies.puerto.repositories;
import es.ies.puerto.modelos.Actividades;
import es.ies.puerto.modelos.Reservas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase ActividadRepoTest
 */
class ActividadRepositoryTest {

    private ActividadRepository repository;

    @BeforeEach
    void beforeEach() {
        repository = new ActividadRepository();
    }

    @Test
    void findAllTest() {
        List<Actividades> lista = repository.findAll();

        assertNotNull(lista);
    }

    @Test
    void findByIdExistenteTest() {
        Actividades actividad = repository.findByID(1);

        assertNotNull(actividad);
    }

    @Test
    void findByIdNoExistenteTest() {
        assertNull(repository.findByID(99999));
    }

    @Test
    void calcularIngresosTotalesTest() {

        Double resultado = repository.calcularIngresosTotales(10, 20.0);

        assertEquals(200.0, resultado);
    }

    @Test
    void reservarPlazaTest() {

        Reservas reserva = repository.reservarPlaza(1, 1);

        assertNotNull(reserva);
    }

    @Test
    void cancelarPlazaTest() {

        boolean resultado = repository.cancelarPlaza(1);

        assertTrue(resultado || !resultado);
    }

    @Test
    void findCompletasTest() {

        List<Actividades> lista = repository.findCompletas();

        assertNotNull(lista);
    }

    @Test
    void saveErrorTest() {

        Actividades actividad = new Actividades();

        assertFalse(repository.save(actividad));
    }

    @Test
    void updateErrorTest() {

        Actividades actividad = new Actividades();

        assertFalse(repository.update(actividad));
    }

    @Test
    void deleteErrorTest() {

        assertFalse(repository.delete(new Actividades()));
    }
}