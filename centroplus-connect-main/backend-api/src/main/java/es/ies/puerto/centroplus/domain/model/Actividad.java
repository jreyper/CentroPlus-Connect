package es.ies.puerto.centroplus.domain.model;

/**
 * Modelo de dominio que representa una actividad dentro del sistema
 * @author jreyper
 * @version 1.0.0
 */
public class Actividad {
    private Long id;
    private String nombre;
    private String tipoActividad;
    private Integer duracion;
    private Double precio;
    private Integer plazasMaximas;
    private Integer plazasOcupadas;

    /**
     * Constructor vacío
     */
    public Actividad() {}

    /**
     * Inicializa una actividad con todos sus atributos.
     * @param id identificador de la actividad
     * @param nombre nombre asignado
     * @param tipoActividad categoría de la actividad
     * @param duracion tiempo de duración
     * @param precio coste de la actividad
     * @param plazasMaximas capacidad máxima permitida
     * @param plazasOcupadas plazas actualmente ocupadas
     */
    public Actividad(Long id, String nombre, String tipoActividad, Integer duracion, Double precio, Integer plazasMaximas, Integer plazasOcupadas) {
        this.id = id;
        this.nombre = nombre;
        this.tipoActividad = tipoActividad;
        this.duracion = duracion;
        this.precio = precio;
        this.plazasMaximas = plazasMaximas;
        this.plazasOcupadas = plazasOcupadas;
    }

    /**
     * Calcula las plazas que quedan disponibles.
     * @return plazas libres
     */
    public Integer getPlazasDisponibles() {
        return plazasMaximas - plazasOcupadas;
    }

    /**
     * Comprueba si la actividad ya no dispone de plazas libres.
     * @return true cuando no quedan plazas disponibles
     */
    public boolean estaCompleta() {
        return getPlazasDisponibles() <= 0;
    }

    /**
     * Obtiene el identificador de la actividad.
     * @return identificador único
     */
    public Long getId() {
        return id;
    }

    /**
     * Devuelve el nombre de la actividad.
     * @return nombre registrado
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Recupera la categoría de la actividad.
     * @return tipo de actividad
     */
    public String getTipoActividad() {
        return tipoActividad;
    }

    /**
     * Obtiene la duración establecida.
     * @return duración de la actividad
     */
    public Integer getDuracion() {
        return duracion;
    }

    /**
     * Devuelve el precio asignado.
     * @return importe de la actividad
     */
    public Double getPrecio() {
        return precio;
    }

    /**
     * Recupera el máximo de plazas permitidas.
     * @return plazas máximas
     */
    public Integer getPlazasMaximas() {
        return plazasMaximas;
    }

    /**
     * Obtiene la cantidad de plazas ocupadas.
     * @return plazas reservadas
     */
    public Integer getPlazasOcupadas() {
        return plazasOcupadas;
    }

    /**
     * Actualiza el identificador de la actividad.
     * @param id nuevo identificador
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Modifica el nombre de la actividad.
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Cambia el tipo de actividad.
     * @param tipoActividad nueva categoría
     */
    public void setTipoActividad(String tipoActividad) {
        this.tipoActividad = tipoActividad;
    }

    /**
     * Establece una nueva duración.
     * @param duracion duración actualizada
     */
    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    /**
     * Modifica el precio de la actividad.
     * @param precio nuevo importe
     */
    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    /**
     * Define el límite máximo de plazas.
     * @param plazasMaximas cantidad máxima permitida
     */
    public void setPlazasMaximas(Integer plazasMaximas) {
        this.plazasMaximas = plazasMaximas;
    }

    /**
     * Actualiza el número de plazas ocupadas.
     * @param plazasOcupadas plazas actualmente reservadas
     */
    public void setPlazasOcupadas(Integer plazasOcupadas) {
        this.plazasOcupadas = plazasOcupadas;
    }
}