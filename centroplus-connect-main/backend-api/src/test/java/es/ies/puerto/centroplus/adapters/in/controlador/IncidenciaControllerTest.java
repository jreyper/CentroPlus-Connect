package es.ies.puerto.centroplus.adapters.in.controlador;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import es.ies.puerto.centroplus.adapters.in.api.incidencia.IncidenciaRequest;
import es.ies.puerto.centroplus.adapters.in.api.incidencia.IncidenciaResponse;
import es.ies.puerto.centroplus.business.ports.IncidenciaServicePort;
import es.ies.puerto.centroplus.domain.model.Incidencia;
/**
 * Validación del comportamiento del controlador de incidencias
 * @author jreyper
 * @version 1.0.0
 */
class IncidenciaControllerTest {
    private IncidenciaServicePort incidenciaServicePort;
    private IncidenciaController incidenciaController;
    /**
     * Inicializa las dependencias utilizadas en los tests
     */
    @BeforeEach
    void setUp() {
        incidenciaServicePort = mock(IncidenciaServicePort.class);
        incidenciaController = new IncidenciaController(incidenciaServicePort);
    }
    /**
     * Comprueba la recuperación de todas las incidencias registradas
     */
    @Test
    void obtenerIncidenciasDebeDevolverLista() {
        Incidencia incidencia = new Incidencia(1L, 1L, "Gotera", "Hay una gotera", "2024-06-08", "ABIERTA");
        when(incidenciaServicePort.findAll()).thenReturn(List.of(incidencia));
        List<IncidenciaResponse> resultado = incidenciaController.listarIncidencias();
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Gotera", resultado.get(0).getAsunto());
        verify(incidenciaServicePort, times(1)).findAll();
    }
    /**
     * Verifica la obtención de una incidencia existente
     */
    @Test
    void obtenerIncidenciaDebeDevolverIncidenciaSiExiste() {
        Incidencia incidencia = new Incidencia(1L, 1L, "Gotera", "Hay una gotera", "2024-06-08", "ABIERTA");
        when(incidenciaServicePort.findById(1L)).thenReturn(Optional.of(incidencia));
        ResponseEntity<IncidenciaResponse> resultado = incidenciaController.buscarIncidencia(1L);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals("Gotera", resultado.getBody().getAsunto());
        verify(incidenciaServicePort, times(1)).findById(1L);
    }
    /**
     * Comprueba el alta correcta de una incidencia
     */
    @Test
    void saveDebeGuardarIncidencia() {
        IncidenciaRequest request = new IncidenciaRequest();
        request.setAsunto("Gotera");
        Incidencia incidenciaGuardada = new Incidencia(1L, 1L, "Gotera", "Hay una gotera", "2024-06-08", "ABIERTA");
        when(incidenciaServicePort.save(any(Incidencia.class))).thenReturn(incidenciaGuardada);
        ResponseEntity<IncidenciaResponse> resultado = incidenciaController.crearIncidencia(request);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals("Gotera", resultado.getBody().getAsunto());
        verify(incidenciaServicePort).save(any(Incidencia.class));
    }
    /**
     * Verifica la modificación de una incidencia previamente creada
     */
    @Test
    void updateDebeActualizarIncidenciaSiExiste() {
        IncidenciaRequest request = new IncidenciaRequest();
        request.setAsunto("Gotera Actualizada");
        Incidencia incidenciaActualizada = new Incidencia(1L, 1L, "Gotera Actualizada", "Hay una gotera", "2024-06-08", "ABIERTA");
        when(incidenciaServicePort.update(eq(1L), any(Incidencia.class))).thenReturn(Optional.of(incidenciaActualizada));
        ResponseEntity<IncidenciaResponse> resultado = incidenciaController.modificarIncidencia(1L, request);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals("Gotera Actualizada", resultado.getBody().getAsunto());
        verify(incidenciaServicePort, times(1)).update(eq(1L), any(Incidencia.class));
    }
    /**
     * Comprueba la eliminación satisfactoria de una incidencia
     */
    @Test
    void deleteDebeEliminarIncidenciaSiExiste() {
        when(incidenciaServicePort.delete(1L)).thenReturn(true);
        ResponseEntity<Void> resultado = incidenciaController.eliminarIncidencia(1L);
        assertEquals(HttpStatus.NO_CONTENT, resultado.getStatusCode());
        verify(incidenciaServicePort, times(1)).delete(1L);
    }
}