package es.ies.puerto.centroplus.adapters.in.api.actividad;

/**
 * Clase encargada de devolver la información de una actividad.
 * @author jreyper
 * @version 1.0.0
 */
public class ActividadResponse {

    private Long id;
    private String nombre;
    private String tipoActividad;
    private Integer duracion;
    private Double precio;
    private Integer plazasMaximas;
    private Integer plazasOcupadas;
    private Integer plazasDisponibles;

    /**
     * Constructor vacio
     */
    public ActividadResponse() {}

    /**
     * Constructor que inicializa todos los datos de la actividad.
     * @param id identificador único
     * @param nombre nombre de la actividad
     * @param tipoActividad tipo de actividad
     * @param duracion tiempo de duración
     * @param precio coste de la actividad
     * @param plazasMaximas capacidad máxima permitida
     * @param plazasOcupadas plazas ya reservadas
     * @param plazasDisponibles plazas libres disponibles
     */
    public ActividadResponse(Long id, String nombre, String tipoActividad,
        Integer duracion, Double precio, Integer plazasMaximas, Integer plazasOcupadas,
        Integer plazasDisponibles) {
        this.id = id;
        this.nombre = nombre;
        this.tipoActividad = tipoActividad;
        this.duracion = duracion;
        this.precio = precio;
        this.plazasMaximas = plazasMaximas;
        this.plazasOcupadas = plazasOcupadas;
        this.plazasDisponibles = plazasDisponibles;
    }

    /**
     * Devuelve el identificador de la actividad.
     * @return id de la actividad
     */
    public Long getId() {
        return id;
    }

    /**
     * Obtiene el nombre asociado a la actividad.
     * @return nombre de la actividad
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene la categoría de la actividad.
     * @return tipo de actividad
     */
    public String getTipoActividad() {
        return tipoActividad;
    }

    /**
     * Recupera la duración establecida.
     * @return duración en el formato correspondiente
     */
    public Integer getDuracion() {
        return duracion;
    }

    /**
     * Devuelve el importe de la actividad.
     * @return precio asignado
     */
    public Double getPrecio() {
        return precio;
    }

    /**
     * Consulta el límite máximo de participantes.
     * @return plazas máximas
     */
    public Integer getPlazasMaximas() {
        return plazasMaximas;
    }

    /**
     * Consulta las plazas ya ocupadas.
     * @return plazas ocupadas
     */
    public Integer getPlazasOcupadas() {
        return plazasOcupadas;
    }

    /**
     * Consulta las plazas que aún quedan libres.
     * @return plazas disponibles
     */
    public Integer getPlazasDisponibles() {
        return plazasDisponibles;
    }

    /**
     * Actualiza el identificador.
     * @param id nuevo identificador
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Actualiza el nombre de la actividad.
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Actualiza el tipo de actividad.
     * @param tipoActividad nuevo tipo
     */
    public void setTipoActividad(String tipoActividad) {
        this.tipoActividad = tipoActividad;
    }

    /**
     * Modifica la duración de la actividad.
     * @param duracion nueva duración
     */
    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    /**
     * Modifica el precio asignado.
     * @param precio nuevo precio
     */
    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    /**
     * Actualiza el número máximo de plazas.
     * @param plazasMaximas nuevo límite de plazas
     */
    public void setPlazasMaximas(Integer plazasMaximas) {
        this.plazasMaximas = plazasMaximas;
    }

    /**
     * Actualiza las plazas ocupadas.
     * @param plazasOcupadas plazas ocupadas actuales
     */
    public void setPlazasOcupadas(Integer plazasOcupadas) {
        this.plazasOcupadas = plazasOcupadas;
    }

    /**
     * Actualiza las plazas disponibles.
     * @param plazasDisponibles plazas libres actuales
     */
    public void setPlazasDisponibles(Integer plazasDisponibles) {
        this.plazasDisponibles = plazasDisponibles;
    }
}