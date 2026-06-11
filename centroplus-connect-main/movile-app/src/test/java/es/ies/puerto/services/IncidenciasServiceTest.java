package es.ies.puerto.services;
import es.ies.puerto.modelos.Incidencias;
import es.ies.puerto.repositories.interfaces.IIncidenciaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase IncidenciasServiceTest
 */
class IncidenciasServiceTest {

    private IIncidenciaRepository repository;
    private IncidenciaService service;

    @BeforeEach
    void beforeEach() {
        repository = mock(IIncidenciaRepository.class);
        service = new IncidenciaService(repository);
    }

    private Incidencias crearIncidenciaValida() {
        return new Incidencias(
                1,
                1,
                "Problema acceso",
                "No puedo entrar al sistema",
                new Date(),
                "ABIERTA");
    }

    @Test
    void findAllTest() {

        when(repository.findAll())
                .thenReturn(List.of(crearIncidenciaValida()));

        List<Incidencias> resultado = service.findAll();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
    }

    @Test
    void findByIdOkTest() {

        Incidencias incidencia = crearIncidenciaValida();

        when(repository.findByID(1))
                .thenReturn(incidencia);

        Incidencias resultado = service.findByID(1);

        assertNotNull(resultado);
        assertEquals(incidencia, resultado);
    }

    @Test
    void findByIdNullTest() {

        assertNull(service.findByID(null));

        verify(repository, never()).findByID(any());
    }

    @Test
    void findByIdMenorQueUnoTest() {

        assertNull(service.findByID(0));

        verify(repository, never()).findByID(any());
    }

    @Test
    void saveOkTest() {

        Incidencias incidencia = crearIncidenciaValida();

        when(repository.save(incidencia))
                .thenReturn(true);

        assertTrue(service.save(incidencia));

        verify(repository).save(incidencia);
    }

    @Test
    void saveNullTest() {

        assertFalse(service.save(null));

        verify(repository, never()).save(any());
    }

    @Test
    void saveEstadoInvalidoTest() {

        Incidencias incidencia = new Incidencias(
                1,
                1,
                "Problema acceso",
                "Descripcion",
                new Date(),
                "PENDIENTE");

        assertFalse(service.save(incidencia));

        verify(repository, never()).save(any());
    }

    @Test
    void updateOkTest() {

        Incidencias incidencia = crearIncidenciaValida();

        when(repository.update(incidencia))
                .thenReturn(true);

        assertTrue(service.update(incidencia));

        verify(repository).update(incidencia);
    }

    @Test
    void updateNullTest() {

        assertFalse(service.update(null));

        verify(repository, never()).update(any());
    }

    @Test
    void deleteOkTest() {

        when(repository.delete(1))
                .thenReturn(true);

        assertTrue(service.delete(1));

        verify(repository).delete(1);
    }

    @Test
    void deleteNullTest() {

        assertFalse(service.delete(null));

        verify(repository, never()).delete(any());
    }

    @Test
    void deleteIdInvalidoTest() {

        assertFalse(service.delete(0));

        verify(repository, never()).delete(any());
    }

    @Test
    void incidenciasPorIdUsuarioOkTest() {

        when(repository.incidenciasPorIdUsuario(1))
                .thenReturn(List.of(crearIncidenciaValida()));

        List<Incidencias> resultado = service.incidenciasPorIdUsuario(1);

        assertEquals(1, resultado.size());
    }

    @Test
    void incidenciasPorIdUsuarioNullTest() {

        List<Incidencias> resultado = service.incidenciasPorIdUsuario(null);

        assertTrue(resultado.isEmpty());

        verify(repository, never())
                .incidenciasPorIdUsuario(any());
    }

    @Test
    void incidenciasPorIdUsuarioInvalidoTest() {

        List<Incidencias> resultado = service.incidenciasPorIdUsuario(0);

        assertTrue(resultado.isEmpty());

        verify(repository, never())
                .incidenciasPorIdUsuario(any());
    }
}