package es.ies.puerto.centroplus.adapters.out.persistencia.incidencia;
import jakarta.persistence.*;

/**
 * Entidad de persistencia utilizada para almacenar la información
 * de las incidencias en la base de datos
 * @author jreyper
 * @version 1.0.0
 */
@Entity
@Table(name = "incidencias")
public class IncidenciaJpaEntity {

    /**
     * Identificador único generado automáticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "asunto")
    private String asunto;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "fecha")
    private String fecha;

    @Column(name = "estado")
    private String estado;

    /**
     * Constructor vacío requerido por JPA.
     */
    public IncidenciaJpaEntity() {}

    /**
     * Obtiene el identificador de la incidencia
     * @return identificador único
     */
    public Long getId() {
        return id;
    }

    /**
     * Devuelve el identificador del usuario asociado
     * @return id del usuario
     */
    public Long getIdUsuario() {
        return idUsuario;
    }

    /**
     * Recupera el asunto registrado para la incidencia
     * @return asunto de la incidencia
     */
    public String getAsunto() {
        return asunto;
    }

    /**
     * Obtiene la descripción almacenada
     * @return descripción de la incidencia
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Devuelve la fecha asociada al registro
     * @return fecha de la incidencia
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Recupera el estado actual de la incidencia
     * @return estado registrado
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Asigna un nuevo identificador
     * @param id identificador de la incidencia
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Actualiza el identificador del usuario relacionado
     * @param idUsuario nuevo identificador de usuario
     */
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Modifica el asunto de la incidencia
     * @param asunto nuevo asunto
     */
    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    /**
     * Cambia la descripción almacenada
     * @param descripcion nueva descripción
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Actualiza la fecha asociada a la incidencia
     * @param fecha nueva fecha
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Modifica el estado actual del registro
     * @param estado nuevo estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}