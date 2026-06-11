package es.ies.puerto.centroplus.adapters.in.api.reserva;

/**
 * Clase encargada de devolver la información de una reserva
 * @author jreyper
 * @version 1.0.0
 */
public class ReservaResponse {

    private Long id;
    private Long idUsuario;
    private Long idActividad;
    private String fecha;
    private String estado;

    /**
     * Constructor vacío
     */
    public ReservaResponse() {}

    /**
     * Constructor que inicializa todos los atributos de la reserva
     * @param id identificador de la reserva
     * @param idUsuario identificador del usuario
     * @param idActividad identificador de la actividad
     * @param fecha fecha asociada a la reserva
     * @param estado estado actual de la reserva
     */
    public ReservaResponse(Long id, Long idUsuario, Long idActividad,
        String fecha, String estado) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.idActividad = idActividad;
        this.fecha = fecha;
        this.estado = estado;
    }

    /**
     * Obtiene el identificador de la reserva.
     * @return identificador de la reserva
     */
    public Long getId() {
        return id;
    }

    /**
     * Devuelve el identificador del usuario
     * @return identificador del usuario
     */
    public Long getIdUsuario() {
        return idUsuario;
    }

    /**
     * Devuelve el identificador de la actividad.
     * @return identificador de la actividad
     */
    public Long getIdActividad() {
        return idActividad;
    }

    /**
     * Obtiene la fecha registrada para la reserva.
     * @return fecha de la reserva
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Recupera el estado actual de la reserva.
     * @return estado de la reserva
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Actualiza el identificador de la reserva.
     * @param id nuevo identificador
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Modifica el identificador del usuario.
     * @param idUsuario nuevo identificador de usuario
     */
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Modifica el identificador de la actividad.
     * @param idActividad nuevo identificador de actividad
     */
    public void setIdActividad(Long idActividad) {
        this.idActividad = idActividad;
    }

    /**
     * Actualiza la fecha asociada a la reserva
     * @param fecha nueva fecha
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Cambia el estado de la reserva
     * @param estado nuevo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}