package es.ies.puerto.centroplus;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada principal para iniciar la aplicación CentroPlus API
 * @author jreyper
 * @version 1.0.0
 */
@SpringBootApplication
public class CentroplusApiApplicacion {

    /**
     * Ejecuta el arranque de la aplicación Spring Boot.
     * @param args parámetros recibidos al iniciar la aplicación
     */
    public static void main(String[] args) {
        SpringApplication.run(CentroplusApiApplicacion.class, args);
    }
}