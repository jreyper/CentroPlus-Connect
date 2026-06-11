package es.ies.puerto.centroplus.adapters.in.controlador;
import es.ies.puerto.centroplus.adapters.in.api.HealthResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador encargado de proporcionar información sobre el
 * estado operativo de la aplicación
 * @author jreyper
 * @version 1.0.0
 */
@RestController
@RequestMapping("api/v1/health")
public class HealthController {

    /**
     * Devuelve una respuesta indicando que el servicio se encuentra activo
     * @return información del estado actual de la aplicación
     */
    @GetMapping
    public HealthResponse obtenerEstado() {
        return new HealthResponse("UP", "centroplus-connect API");
    }
}