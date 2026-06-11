package es.ies.puerto.centroplus.domain.model;

/**
 * Modelo de dominio utilizado para representar una reserva dentro del sistema
 * @author jreyper
 * @version 1.0.0
 */
public class Reserva {
    private Long id;
    private Long idUsuario;
    private Long idActividad;
    private String fecha;
    private String estado;

    /**
     * Constructor vacío
     */
    public Reserva() {}

    /**
     * Crea una reserva con todos sus atributos inicializados.
     * @param id identificador de la reserva
     * @param idUsuario identificador del usuario
     * @param idActividad identificador de la actividad
     * @param fecha fecha asociada a la reserva
     * @param estado estado actual de la reserva
     */
    public Reserva(Long id, Long idUsuario, Long idActividad, String fecha, String estado) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.idActividad = idActividad;
        this.fecha = fecha;
        this.estado = estado;
    }

    /**
     * Devuelve el identificador de la reserva.
     * @return id de la reserva
     */
    public Long getId() {
        return id;
    }

    /**
     * Obtiene el identificador del usuario asociado.
     * @return id del usuario
     */
    public Long getIdUsuario() {
        return idUsuario;
    }

    /**
     * Recupera el identificador de la actividad reservada.
     * @return id de la actividad
     */
    public Long getIdActividad() {
        return idActividad;
    }

    /**
     * Devuelve la fecha registrada para la reserva.
     * @return fecha de la reserva
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Obtiene el estado actual de la reserva.
     * @return estado registrado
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
     * Modifica el identificador del usuario asociado.
     * @param idUsuario nuevo id de usuario
     */
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Cambia el identificador de la actividad vinculada.
     * @param idActividad nuevo id de actividad
     */
    public void setIdActividad(Long idActividad) {
        this.idActividad = idActividad;
    }

    /**
     * Establece una nueva fecha para la reserva.
     * @param fecha fecha actualizada
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Modifica el estado asociado a la reserva.
     * @param estado nuevo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}