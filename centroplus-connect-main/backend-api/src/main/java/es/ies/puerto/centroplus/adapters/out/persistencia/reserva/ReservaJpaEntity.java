package es.ies.puerto.centroplus.adapters.out.persistencia.reserva;
import jakarta.persistence.*;

/**
 * Entidad de persistencia que almacena la información de las reservas
 * dentro de la base de datos
 * @author jreyper
 * @version 1.0.0
 */
@Entity
@Table(name = "reservas")
public class ReservaJpaEntity {

    /**
     * Identificador único generado automáticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "id_actividad")
    private Long idActividad;

    @Column(name = "fecha")
    private String fecha;

    @Column(name = "estado")
    private String estado;

    /**
     * Constructor vacío requerido por JPA.
     */
    public ReservaJpaEntity() {}

    /**
     * Obtiene el identificador de la reserva
     * @return identificador único de la reserva
     */
    public Long getId() {
        return id;
    }

    /**
     * Recupera el identificador del usuario asociado
     * @return id del usuario
     */
    public Long getIdUsuario() {
        return idUsuario;
    }

    /**
     * Devuelve el identificador de la actividad reservada
     * @return id de la actividad
     */
    public Long getIdActividad() {
        return idActividad;
    }

    /**
     * Obtiene la fecha registrada para la reserva
     * @return fecha de la reserva
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Recupera el estado actual de la reserva
     * @return estado registrado
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Actualiza el identificador de la reserva
     * @param id nuevo identificador
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Modifica el identificador del usuario
     * @param idUsuario nuevo id de usuario
     */
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Establece el identificador de la actividad
     * @param idActividad nuevo id de actividad
     */
    public void setIdActividad(Long idActividad) {
        this.idActividad = idActividad;
    }

    /**
     * Cambia la fecha asociada a la reserva
     * @param fecha nueva fecha
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Actualiza el estado de la reserva
     * @param estado nuevo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}