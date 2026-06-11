package es.ies.puerto.services;
import es.ies.puerto.modelos.Actividades;
import es.ies.puerto.modelos.Reservas;
import es.ies.puerto.modelos.Usuarios;
import es.ies.puerto.repositories.interfaces.IActividadRepository;
import es.ies.puerto.repositories.interfaces.IReservaRepository;
import es.ies.puerto.repositories.interfaces.IUsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase ReservaServiceTest
 */
class ReservaServiceTest {

    private IReservaRepository reservaRepository;
    private IUsuarioRepository usuarioRepository;
    private IActividadRepository actividadRepository;

    private ReservaService service;

    @BeforeEach
    void beforeEach() {
        reservaRepository = mock(IReservaRepository.class);
        usuarioRepository = mock(IUsuarioRepository.class);
        actividadRepository = mock(IActividadRepository.class);

        service = new ReservaService(
                reservaRepository,
                usuarioRepository,
                actividadRepository);
    }

    private Reservas crearReservaValida() {
        return new Reservas(
                1,
                1,
                1,
                new Date(),
                "ACTIVA");
    }

    @Test
    void findAllTest() {

        when(reservaRepository.findAll())
                .thenReturn(List.of(crearReservaValida()));

        assertEquals(1, service.findAll().size());
    }

    @Test
    void findByIdOkTest() {

        Reservas reserva = crearReservaValida();

        when(reservaRepository.findByID(1))
                .thenReturn(reserva);

        assertEquals(reserva, service.findByID(1));
    }

    @Test
    void findByIdNullTest() {

        assertNull(service.findByID(null));

        verify(reservaRepository, never()).findByID(any());
    }

    @Test
    void saveOkTest() {

        Reservas reserva = crearReservaValida();

        when(usuarioRepository.findByID(1))
                .thenReturn(mock(Usuarios.class));

        when(actividadRepository.findByID(1))
                .thenReturn(
                        new Actividades(
                                1,
                                "Yoga",
                                "DEPORTIVA",
                                60,
                                20.0,
                                20,
                                5));

        when(reservaRepository.numeroDePlazasDisponibles(1))
                .thenReturn(10);

        when(reservaRepository.findAll())
                .thenReturn(new ArrayList<>());

        when(actividadRepository.reservarPlaza(1, 1))
                .thenReturn(crearReservaValida());

        when(reservaRepository.save(reserva))
                .thenReturn(true);

        assertTrue(service.save(reserva));
    }

    @Test
    void saveReservaNullTest() {

        assertFalse(service.save(null));

        verify(reservaRepository, never()).save(any());
    }

    @Test
    void saveUsuarioNoExisteTest() {

        Reservas reserva = crearReservaValida();

        when(usuarioRepository.findByID(1))
                .thenReturn(null);

        assertFalse(service.save(reserva));
    }

    @Test
    void saveActividadNoExisteTest() {

        Reservas reserva = crearReservaValida();

        when(usuarioRepository.findByID(1))
                .thenReturn(mock(Usuarios.class));

        when(actividadRepository.findByID(1))
                .thenReturn(null);

        assertFalse(service.save(reserva));
    }

    @Test
    void saveSinPlazasTest() {

        Reservas reserva = crearReservaValida();

        when(usuarioRepository.findByID(1))
                .thenReturn(mock(Usuarios.class));

        when(actividadRepository.findByID(1))
                .thenReturn(mock(Actividades.class));

        when(reservaRepository.numeroDePlazasDisponibles(1))
                .thenReturn(0);

        assertFalse(service.save(reserva));
    }

    @Test
    void saveReservaDuplicadaTest() {

        Reservas reserva = crearReservaValida();

        List<Reservas> reservas = new ArrayList<>();
        reservas.add(crearReservaValida());

        when(usuarioRepository.findByID(1))
                .thenReturn(mock(Usuarios.class));

        when(actividadRepository.findByID(1))
                .thenReturn(mock(Actividades.class));

        when(reservaRepository.numeroDePlazasDisponibles(1))
                .thenReturn(5);

        when(reservaRepository.findAll())
                .thenReturn(reservas);

        assertFalse(service.save(reserva));
    }

    @Test
    void saveErrorReservarPlazaTest() {

        Reservas reserva = crearReservaValida();

        when(usuarioRepository.findByID(1))
                .thenReturn(mock(Usuarios.class));

        when(actividadRepository.findByID(1))
                .thenReturn(mock(Actividades.class));

        when(reservaRepository.numeroDePlazasDisponibles(1))
                .thenReturn(5);

        when(reservaRepository.findAll())
                .thenReturn(new ArrayList<>());

        when(actividadRepository.reservarPlaza(1, 1))
                .thenReturn(null);

        assertFalse(service.save(reserva));
    }

    @Test
    void updateOkTest() {

        Reservas reserva = crearReservaValida();

        when(reservaRepository.update(reserva))
                .thenReturn(true);

        assertTrue(service.update(reserva));
    }

    @Test
    void updateErrorTest() {

        assertFalse(service.update(null));

        verify(reservaRepository, never()).update(any());
    }

    @Test
    void deleteOkTest() {

        Reservas reserva = crearReservaValida();

        when(reservaRepository.findByID(1))
                .thenReturn(reserva);

        when(reservaRepository.delete(1))
                .thenReturn(true);

        assertTrue(service.delete(1));

        verify(actividadRepository).cancelarPlaza(1);
    }

    @Test
    void deleteIdInvalidoTest() {

        assertFalse(service.delete(null));

        verify(reservaRepository, never()).delete(any());
    }

    @Test
    void deleteReservaNoExisteTest() {

        when(reservaRepository.findByID(1))
                .thenReturn(null);

        assertFalse(service.delete(1));
    }

    @Test
    void numeroPlazasDisponiblesOkTest() {

        when(reservaRepository.numeroDePlazasDisponibles(1))
                .thenReturn(7);

        assertEquals(
                7,
                service.numeroDePlazasDisponibles(1));
    }

    @Test
    void numeroPlazasDisponiblesErrorTest() {

        assertEquals(
                -1,
                service.numeroDePlazasDisponibles(null));
    }
}