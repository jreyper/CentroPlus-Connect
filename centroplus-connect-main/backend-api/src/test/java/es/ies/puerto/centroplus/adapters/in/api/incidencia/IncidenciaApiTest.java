package es.ies.puerto.centroplus.adapters.in.api.incidencia;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/**
 * Verificación del funcionamiento de los DTOs de Incidencia
 * @author jreyper
 * @version 1.0.0
 */
class IncidenciaApiTest {
    private IncidenciaRequest request;
    private IncidenciaResponse response;
    /**
     * Inicializa los objetos necesarios antes de cada ejecución
     */
    @BeforeEach
    void setUp() {
        request = new IncidenciaRequest();
        response = new IncidenciaResponse(1L, 1L, "Asunto", "Descripcion", "2024-06-08", "ABIERTA");
    }
    /**
     * Comprueba la asignación y recuperación de datos en IncidenciaRequest
     */
    @Test
    void testRequestGettersSetters() {
        request.setIdUsuario(2L);
        request.setAsunto("Nuevo Asunto");
        request.setDescripcion("Nueva Descripcion");
        request.setFecha("2024-06-09");
        request.setEstado("CERRADA");
        assertEquals(2L, request.getIdUsuario());
        assertEquals("Nuevo Asunto", request.getAsunto());
        assertEquals("Nueva Descripcion", request.getDescripcion());
        assertEquals("2024-06-09", request.getFecha());
        assertEquals("CERRADA", request.getEstado());
    }
    /**
     * Valida el correcto comportamiento de los getters y setters en IncidenciaResponse
     */
    @Test
    void testResponseGettersSetters() {
        response.setId(2L);
        response.setIdUsuario(2L);
        response.setAsunto("Nuevo Asunto");
        response.setDescripcion("Nueva Descripcion");
        response.setFecha("2024-06-09");
        response.setEstado("CERRADA");
        assertEquals(2L, response.getId());
        assertEquals(2L, response.getIdUsuario());
        assertEquals("Nuevo Asunto", response.getAsunto());
        assertEquals("Nueva Descripcion", response.getDescripcion());
        assertEquals("2024-06-09", response.getFecha());
        assertEquals("CERRADA", response.getEstado());
    }
}