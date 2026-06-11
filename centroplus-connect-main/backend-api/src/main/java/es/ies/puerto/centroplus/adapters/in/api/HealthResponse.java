package es.ies.puerto.centroplus.adapters.in.api;

/**
 * Clase utilizada para devolver información sobre el estado de la aplicación.
 *
 * @author jreyper
 * @version 1.0.0
 */
public class HealthResponse {

    private String status;
    private String application;

    /**
     * Constructor vacío
     */
    public HealthResponse() {}

    /**
     * Constructor que inicializa los atributos de la respuesta
     * @param status estado actual de la aplicación
     * @param application nombre de la aplicación
     */
    public HealthResponse(String status, String application) {
        this.status = status;
        this.application = application;
    }

    /**
     * Obtiene el estado actual de la aplicación
     * @return estado de la aplicación
     */
    public String getStatus() {
        return status;
    }

    /**
     * Devuelve el nombre de la aplicación
     * @return nombre de la aplicación
     */
    public String getApplication() {
        return application;
    }

    /**
     * Actualiza el estado de la aplicación
     * @param status nuevo estado
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Modifica el nombre de la aplicación
     * @param application nuevo nombre de la aplicación
     */
    public void setApplication(String application) {
        this.application = application;
    }
}