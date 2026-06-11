package es.ies.puerto.repositories;
import es.ies.puerto.modelos.Reservas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase ReservaRepoTest
 */
class ReservaRepositoryTest {

    private ReservaRepository repository;

    @BeforeEach
    void beforeEach() {
        repository = new ReservaRepository();
    }

    @Test
    void findAllTest() {

        List<Reservas> lista = repository.findAll();

        assertNotNull(lista);
    }

    @Test
    void findByIdExistenteTest() {

        Reservas reserva = repository.findByID(1);

        assertNotNull(reserva);
    }

    @Test
    void findByIdNoExistenteTest() {

        assertNull(repository.findByID(99999));
    }

    @Test
    void numeroDePlazasDisponiblesTest() {

        Integer plazas = repository.numeroDePlazasDisponibles(1);

        assertNotNull(plazas);
    }

    @Test
    void saveUpdateDeleteTest() {

        Reservas reserva = new Reservas(
                999,
                1,
                1,
                new Date(),
                "ACTIVA");

        boolean save = repository.save(reserva);

        assertTrue(save);

        reserva.setEstado("CANCELADA");

        boolean update = repository.update(reserva);

        assertTrue(update);

        boolean delete = repository.delete(999);

        assertTrue(delete);
    }

    @Test
    void numeroDePlazasDisponiblesErrorTest() {

        Integer plazas = repository.numeroDePlazasDisponibles(99999);

        assertNotNull(plazas);
    }
}