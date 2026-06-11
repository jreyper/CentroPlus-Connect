package es.ies.puerto.centroplus.adapters.in.controlador;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import es.ies.puerto.centroplus.adapters.in.api.HealthResponse;
/**
 * Comprobación del endpoint de estado del sistema
 * @author jreyper
 * @version 1.0.0
 */
class HealthControllerTest {
    private HealthController healthController;
    /**
     * Prepara el controlador antes de cada ejecución
     */
    @BeforeEach
    void setUp() {
        healthController = new HealthController();
    }
    /**
     * Verifica que el servicio responde correctamente
     */
    @Test
    void checkHealthDebeDevolverStatusOk() {
        HealthResponse resultado = healthController.obtenerEstado();
        assertNotNull(resultado);
        assertEquals("UP", resultado.getStatus());
    }
}