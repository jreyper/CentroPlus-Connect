package es.ies.puerto.centroplus.adapters.in.api.reserva;

/**
 * Clase utilizada para recibir los datos de una reserva.
 * @author jreyper
 * @version 1.0.0
 */
public class ReservaRequest {

    private Long idUsuario;
    private Long idActividad;
    private String fecha;
    private String estado;

    /**
     * Constructor vacío
     */
    public ReservaRequest() {}

    /**
     * Obtiene el identificador del usuario relacionado con la reserva.
     * @return identificador del usuario
     */
    public Long getIdUsuario() {
        return idUsuario;
    }

    /**
     * Obtiene el identificador de la actividad reservada.
     * @return identificador de la actividad
     */
    public Long getIdActividad() {
        return idActividad;
    }

    /**
     * Devuelve la fecha asociada a la reserva.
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
     * Actualiza el identificador del usuario.
     * @param idUsuario nuevo identificador de usuario
     */
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Actualiza el identificador de la actividad.
     * @param idActividad nuevo identificador de actividad
     */
    public void setIdActividad(Long idActividad) {
        this.idActividad = idActividad;
    }

    /**
     * Modifica la fecha registrada para la reserva.
     * @param fecha nueva fecha
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Cambia el estado de la reserva.
     * @param estado nuevo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}