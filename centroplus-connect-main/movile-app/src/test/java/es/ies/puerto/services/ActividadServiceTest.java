package es.ies.puerto.services;
import es.ies.puerto.modelos.Actividades;
import es.ies.puerto.modelos.Reservas;
import es.ies.puerto.repositories.interfaces.IActividadRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase ActividadServiceTest
 */
class ActividadServiceTest {

    private IActividadRepository repository;
    private ActividadService service;

    @BeforeEach
    void beforeEach() {
        repository = mock(IActividadRepository.class);
        service = new ActividadService(repository);
    }

    private Actividades crearActividadValida() {
        return new Actividades(
                1,
                "Yoga",
                "DEPORTIVA",
                60,
                20.0,
                20,
                5);
    }

    @Test
    void findByIdOkTest() {

        Actividades actividad = crearActividadValida();

        when(repository.findByID(1))
                .thenReturn(actividad);

        Actividades resultado = service.findByID(1);

        assertNotNull(resultado);
        assertEquals(actividad, resultado);
    }

    @Test
    void findByIdNullTest() {
        assertNull(service.findByID(null));
    }

    @Test
    void saveOkTest() {

        Actividades actividad = crearActividadValida();

        when(repository.save(actividad))
                .thenReturn(true);

        assertTrue(service.save(actividad));

        verify(repository).save(actividad);
    }

    @Test
    void saveErrorTest() {

        assertFalse(service.save(null));

        verify(repository, never()).save(any());
    }

    @Test
    void updateOkTest() {

        Actividades actividad = crearActividadValida();

        when(repository.update(actividad))
                .thenReturn(true);

        assertTrue(service.update(actividad));

        verify(repository).update(actividad);
    }

    @Test
    void updateErrorTest() {

        assertFalse(service.update(null));

        verify(repository, never()).update(any());
    }

    @Test
    void deleteOkTest() {

        Actividades actividad = crearActividadValida();

        when(repository.delete(actividad))
                .thenReturn(true);

        assertTrue(service.delete(actividad));

        verify(repository).delete(actividad);
    }

    @Test
    void deleteErrorTest() {

        assertFalse(service.delete(null));

        verify(repository, never()).delete(any());
    }

    @Test
    void reservarPlazaOkTest() {

        Reservas reserva = mock(Reservas.class);

        when(repository.reservarPlaza(1, 1))
                .thenReturn(reserva);

        Reservas resultado = service.reservarPlaza(1, 1);

        assertNotNull(resultado);
        assertEquals(reserva, resultado);
    }

    @Test
    void reservarPlazaErrorTest() {

        assertNull(service.reservarPlaza(null, 1));
        assertNull(service.reservarPlaza(1, null));
    }

    @Test
    void cancelarPlazaOkTest() {

        when(repository.cancelarPlaza(1))
                .thenReturn(true);

        assertTrue(service.cancelarPlaza(1));

        verify(repository).cancelarPlaza(1);
    }

    @Test
    void cancelarPlazaErrorTest() {

        assertFalse(service.cancelarPlaza(null));

        verify(repository, never()).cancelarPlaza(any());
    }

    @Test
    void calcularIngresosTotalesOkTest() {

        when(repository.calcularIngresosTotales(10, 20.0))
                .thenReturn(200.0);

        Double resultado = service.calcularIngresosTotales(10, 20.0);

        assertEquals(200.0, resultado);
    }

    @Test
    void calcularIngresosTotalesErrorPlazasTest() {

        assertEquals(
                0.0,
                service.calcularIngresosTotales(null, 20.0));
    }

    @Test
    void calcularIngresosTotalesErrorPrecioTest() {

        assertEquals(
                0.0,
                service.calcularIngresosTotales(10, null));
    }

    @Test
    void findCompletasTest() {

        when(repository.findCompletas())
                .thenReturn(java.util.List.of(crearActividadValida()));

        assertEquals(
                1,
                service.findCompletas().size());
    }

    @Test
    void findAllTest() {

        when(repository.findAll())
                .thenReturn(java.util.List.of(crearActividadValida()));

        assertEquals(
                1,
                service.findAll().size());
    }
}