package es.ies.puerto.centroplus.adapters.in.api.incidencia;

/**
 * Clase utilizada para devolver los datos de una incidencia
 * @author jreyper
 * @version 1.0.0
 */
public class IncidenciaResponse {

    private Long id;
    private Long idUsuario;
    private String asunto;
    private String descripcion;
    private String fecha;
    private String estado;

    /**
     * Constructor vacío
     */
    public IncidenciaResponse() {}

    /**
     * Constructor que inicializa todos los atributos.
     * @param id identificador de la incidencia
     * @param idUsuario identificador del usuario asociado
     * @param asunto título o asunto de la incidencia
     * @param descripcion detalle de la incidencia
     * @param fecha fecha de creación o registro
     * @param estado estado actual de la incidencia
     */
    public IncidenciaResponse(Long id, Long idUsuario, String asunto, 
        String descripcion, String fecha, String estado) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.asunto = asunto;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = estado;
    }

    /**
     * Obtiene el identificador de la incidencia.
     * @return identificador de la incidencia
     */
    public Long getId() {
        return id;
    }

    /**
     * Obtiene el identificador del usuario.
     * @return identificador del usuario
     */
    public Long getIdUsuario() {
        return idUsuario;
    }

    /**
     * Devuelve el asunto asociado a la incidencia.
     * @return asunto registrado
     */
    public String getAsunto() {
        return asunto;
    }

    /**
     * Recupera la descripción de la incidencia.
     * @return descripción detallada
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Devuelve la fecha registrada.
     * @return fecha de la incidencia
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Obtiene el estado actual.
     * @return estado de la incidencia
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Actualiza el identificador de la incidencia.
     * @param id nuevo identificador
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Actualiza el identificador del usuario.
     * @param idUsuario nuevo identificador de usuario
     */
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Modifica el asunto de la incidencia.
     * @param asunto nuevo asunto
     */
    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    /**
     * Modifica la descripción almacenada.
     * @param descripcion nueva descripción
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Actualiza la fecha de la incidencia.
     * @param fecha nueva fecha
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Cambia el estado actual de la incidencia.
     * @param estado nuevo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}