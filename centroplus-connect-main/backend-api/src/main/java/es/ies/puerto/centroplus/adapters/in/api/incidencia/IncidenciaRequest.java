package es.ies.puerto.centroplus.adapters.in.api.incidencia;

/**
 * Clase utilizada para recibir los datos de una incidencia.
 * @author jreyper
 * @version 1.0.0
 */
public class IncidenciaRequest {

    private Long idUsuario;
    private String asunto;
    private String descripcion;
    private String fecha;
    private String estado;

    /**
     * Constructor vacío.
     */
    public IncidenciaRequest() {}

    /**
     * Obtiene el identificador del usuario asociado.
     * @return identificador del usuario
     */
    public Long getIdUsuario() {
        return idUsuario;
    }

    /**
     * Devuelve el asunto registrado para la incidencia.
     * @return asunto de la incidencia
     */
    public String getAsunto() {
        return asunto;
    }

    /**
     * Recupera la información descriptiva de la incidencia.
     * @return descripción de la incidencia
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Obtiene la fecha asignada a la incidencia.
     * @return fecha de registro
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Devuelve el estado actual de la incidencia.
     * @return estado de la incidencia
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Actualiza el identificador del usuario.
     * @param id nuevo identificador
     */
    public void setIdUsuario(Long id) {
        this.idUsuario = id;
    }

    /**
     * Modifica el asunto de la incidencia.
     * @param asunto nuevo asunto
     */
    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    /**
     * Actualiza la descripción de la incidencia.
     * @param descripcion nueva descripción
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Modifica la fecha asociada a la incidencia.
     * @param fecha nueva fecha
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Cambia el estado de la incidencia.
     * @param estado nuevo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}