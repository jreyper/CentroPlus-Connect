package es.ies.puerto.centroplus.domain.model;

/**
 * Modelo que representa una incidencia registrada en la aplicación
 * @author jreyper
 * @version 1.0.0
 */
public class Incidencia {
    private Long id;
    private Long idUsuario;
    private String asunto;
    private String descripcion;
    private String fecha;
    private String estado;

    /**
     * Constructor vacío
     */
    public Incidencia() {}

    /**
     * Inicializa una incidencia con todos sus datos.
     * @param id identificador de la incidencia
     * @param idUsuario usuario asociado a la incidencia
     * @param asunto título o asunto registrado
     * @param descripcion detalle de la incidencia
     * @param fecha fecha de creación
     * @param estado estado actual de la incidencia
     */
    public Incidencia(Long id, Long idUsuario, String asunto, String descripcion, String fecha, String estado) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.asunto = asunto;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = estado;
    }

    /**
     * Obtiene el identificador de la incidencia.
     * @return id de la incidencia
     */
    public Long getId() {
        return id;
    }

    /**
     * Devuelve el identificador del usuario relacionado.
     * @return id del usuario
     */
    public Long getIdUsuario() {
        return idUsuario;
    }

    /**
     * Recupera el asunto de la incidencia.
     * @return asunto registrado
     */
    public String getAsunto() {
        return asunto;
    }

    /**
     * Obtiene la descripción almacenada.
     * @return descripción de la incidencia
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Devuelve la fecha asociada a la incidencia.
     * @return fecha registrada
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Recupera el estado actual de la incidencia.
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
     * Modifica el identificador del usuario asociado.
     * @param idUsuario nuevo id de usuario
     */
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Cambia el asunto de la incidencia.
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
     * Establece una nueva fecha para la incidencia.
     * @param fecha fecha actualizada
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Modifica el estado de la incidencia.
     * @param estado nuevo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}