package es.ies.puerto.centroplus.adapters.out.persistencia.actividad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad utilizada para representar las actividades almacenadas en la base 
 * de datos mediante JPA
 * @author jreyper
 * @version 1.0.0
 */
@Entity
@Table(name = "actividades")
public class ActividadJpaEntity {

    /**
     * Identificador único generado automáticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") // Clave primaria de la tabla
    private Long id;

    @Column(name = "nombre") // Nombre asignado a la actividad
    private String nombre;

    @Column(name = "tipo_actividad") // Categoría de la actividad
    private String tipoActividad;

    @Column(name = "duracion") // Tiempo de duración de la actividad
    private Integer duracion;

    @Column(name = "precio") // Coste asociado a la actividad
    private Double precio;

    @Column(name = "plazas_maximas") // Capacidad máxima permitida
    private Integer plazasMaximas;

    @Column(name = "plazas_ocupadas") // Número de plazas utilizadas
    private Integer plazasOcupadas;

    /**
     * Constructor vacío requerido para el funcionamiento de JPA.
     */
    public ActividadJpaEntity() {}

    /**
     * Obtiene el identificador de la actividad
     * @return identificador único
     */
    public Long getId() {
        return id;
    }

    /**
     * Devuelve el nombre registrado para la actividad
     * @return nombre de la actividad
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Recupera el tipo o categoría de la actividad
     * @return tipo de actividad
     */
    public String getTipoActividad() {
        return tipoActividad;
    }

    /**
     * Obtiene la duración establecida para la actividad
     * @return duración de la actividad
     */
    public Integer getDuracion() {
        return duracion;
    }

    /**
     * Devuelve el importe asociado a la actividad
     * @return precio registrado
     */
    public Double getPrecio() {
        return precio;
    }

    /**
     * Recupera el límite máximo de participantes
     * @return número máximo de plazas
     */
    public Integer getPlazasMaximas() {
        return plazasMaximas;
    }

    /**
     * Obtiene las plazas que ya se encuentran ocupadas
     * @return plazas ocupadas
     */
    public Integer getPlazasOcupadas() {
        return plazasOcupadas;
    }

    /**
     * Asigna un nuevo identificador
     * @param id identificador de la actividad
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Actualiza el nombre de la actividad
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Modifica la categoría de la actividad
     * @param tipoActividad nuevo tipo de actividad
     */
    public void setTipoActividad(String tipoActividad) {
        this.tipoActividad = tipoActividad;
    }

    /**
     * Establece una nueva duración
     * @param duracion tiempo de duración
     */
    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    /**
     * Cambia el precio asignado
     * @param precio nuevo importe
     */
    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    /**
     * Define el máximo de plazas disponibles
     * @param plazasMaximas cantidad máxima de plazas
     */
    public void setPlazasMaximas(Integer plazasMaximas) {
        this.plazasMaximas = plazasMaximas;
    }

    /**
     * Actualiza el número de plazas ocupadas
     * @param plazasOcupadas plazas actualmente ocupadas
     */
    public void setPlazasOcupadas(Integer plazasOcupadas) {
        this.plazasOcupadas = plazasOcupadas;
    }
}