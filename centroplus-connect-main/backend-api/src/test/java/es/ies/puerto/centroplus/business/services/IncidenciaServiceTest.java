package es.ies.puerto.centroplus.business.services;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import es.ies.puerto.centroplus.adapters.out.persistencia.incidencia.IncidenciaPersistenceAdapter;
import es.ies.puerto.centroplus.domain.model.Incidencia;
/**
 * Verificación de las operaciones disponibles en el servicio de incidencias
 * @author jreyper
 * @version 1.0.0
 */
class IncidenciaServiceTest {
    private IncidenciaPersistenceAdapter incidenciaPersistenceAdapter;
    private IncidenciaService incidenciaService;
    /**
     * Inicializa los componentes requeridos para cada prueba
     */
    @BeforeEach
    void setUp() {
        incidenciaPersistenceAdapter = mock(IncidenciaPersistenceAdapter.class);
        incidenciaService = new IncidenciaService(incidenciaPersistenceAdapter);
    }
    /**
     * Comprueba la recuperación del listado de incidencias
     */
    @Test
    void findAllDebeDevolverIncidencias() {
        Incidencia incidencia = new Incidencia(1L, 1L, "Gotera", "Hay una gotera en el techo", "2024-06-08", "ABIERTA");
        when(incidenciaPersistenceAdapter.findAll()).thenReturn(List.of(incidencia));
        List<Incidencia> resultado = incidenciaService.findAll();
        assertEquals(1, resultado.size());
        assertEquals("Gotera", resultado.get(0).getAsunto());
        verify(incidenciaPersistenceAdapter, times(1)).findAll();
    }
    /**
     * Verifica la búsqueda de una incidencia mediante su identificador
     */
    @Test
    void findByIdDebeDevolverIncidenciaSiExiste() {
        Incidencia incidencia = new Incidencia(1L, 1L, "Gotera", "Hay una gotera en el techo", "2024-06-08", "ABIERTA");
        when(incidenciaPersistenceAdapter.findById(1L)).thenReturn(Optional.of(incidencia));
        Optional<Incidencia> resultado = incidenciaService.findById(1L);
        assertTrue(resultado.isPresent());
        assertEquals("Gotera", resultado.get().getAsunto());
        verify(incidenciaPersistenceAdapter, times(1)).findById(1L);
    }
    /**
     * Comprueba el almacenamiento correcto de una incidencia
     */
    @Test
    void saveDebeGuardarIncidencia() {
        Incidencia incidencia = new Incidencia(1L, 1L, "Gotera", "Hay una gotera en el techo", "2024-06-08", "ABIERTA");
        when(incidenciaPersistenceAdapter.save(incidencia)).thenReturn(incidencia);
        Incidencia resultado = incidenciaService.save(incidencia);
        assertNotNull(resultado);
        assertEquals("Gotera", resultado.getAsunto());
        verify(incidenciaPersistenceAdapter, times(1)).save(incidencia);
    }
    /**
     * Verifica la actualización de una incidencia existente
     */
    @Test
    void updateDebeActualizarIncidenciaSiExiste() {
        Incidencia incidencia = new Incidencia(1L, 1L, "Gotera", "Hay una gotera en el techo", "2024-06-08", "ABIERTA");
        when(incidenciaPersistenceAdapter.findById(1L)).thenReturn(Optional.of(incidencia));
        when(incidenciaPersistenceAdapter.save(incidencia)).thenReturn(incidencia);
        Optional<Incidencia> resultado = incidenciaService.update(1L, incidencia);
        assertTrue(resultado.isPresent());
        assertEquals("Gotera", resultado.get().getAsunto());
        verify(incidenciaPersistenceAdapter, times(1)).findById(1L);
        verify(incidenciaPersistenceAdapter, times(1)).save(incidencia);
    }
    /**
     * Comprueba la eliminación de una incidencia existente
     */
    @Test
    void deleteDebeDevolverTrueSiExiste() {
        when(incidenciaPersistenceAdapter.existsById(1L)).thenReturn(true);
        boolean resultado = incidenciaService.delete(1L);
        assertTrue(resultado);
        verify(incidenciaPersistenceAdapter, times(1)).existsById(1L);
        verify(incidenciaPersistenceAdapter, times(1)).deleteById(1L);
    }
    /**
     * Verifica la respuesta cuando la incidencia no existe
     */
    @Test
    void deleteDebeDevolverFalseSiNoExiste() {
        when(incidenciaPersistenceAdapter.existsById(99L)).thenReturn(false);
        boolean resultado = incidenciaService.delete(99L);
        assertFalse(resultado);
        verify(incidenciaPersistenceAdapter, times(1)).existsById(99L);
        verify(incidenciaPersistenceAdapter, never()).deleteById(99L);
    }
}