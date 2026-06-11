package es.ies.puerto.centroplus.config;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;
/**
 * Clase de configuración utilizada para definir la documentación
 * de la API mediante OpenAPI
 * @author jreyper
 * @version 1.0.0
 */
@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "CentroPlus Connect API", // Nombre mostrado en la documentación
        version = "1.0.0", // Versión actual de la API
        description = "API REST para la gestión de usuarios, actividades, reservas e incidencias", // Información general del servicio
        contact = @Contact(
            name = "Javier Rey", // Responsable de contacto
            email = "jreyper@gmail.com" // Correo de contacto
        )
    )
)
public class OpenApiConfig {}