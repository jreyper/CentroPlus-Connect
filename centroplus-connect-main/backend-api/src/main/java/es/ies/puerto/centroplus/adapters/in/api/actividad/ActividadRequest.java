package es.ies.puerto.centroplus.adapters.in.api.actividad;

/**
 * Clase que almacena la información recibida de una actividad.
 * @author jreyper
 * @version 1.0.0
 */
public class ActividadRequest {

    private String nombre;
    private String tipoActividad;
    private Integer duracion;
    private Double precio;
    private Integer plazasMaximas;
    private Integer plazasOcupadas;

    /**
     * Constructor vacío.
     */
    public ActividadRequest() {
    }

    /**
     * Obtiene el nombre de la actividad.
     * @return nombre de la actividad
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre de la actividad.
     * @param nombre nombre a asignar
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la categoría de la actividad.
     * @return categoría
     */
    public String getTipoActividad() {
        return tipoActividad;
    }

    /**
     * Modifica el tipo de la actividad.
     * @param tipoActividad tipo a asignar
     */
    public void setTipoActividad(String tipoActividad) {
        this.tipoActividad = tipoActividad;
    }

    /**
     * Obtiene la duración de la actividad.
     * @return duración
     */
    public Integer getDuracion() {
        return duracion;
    }

    /**
     * Modifica la duración de la actividad.
     * @param tiempoDuracion nueva duración
     */
    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    /**
     * Obtiene el precio de la actividad.
     * @return precio
     */
    public Double getPrecio() {
        return precio;
    }

    /**
     * Modifica el precio de la actividad.
     * @param precio nuevo coste
     */
    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    /**
     * Obtiene las plazas maximas permitidas.
     * @return plazas maximas
     */
    public Integer getPlazasMaximas() {
        return plazasMaximas;
    }

    /**
     * Modifica las plazas maximas
     * @param plazasMaximas nuevas plazas maximas
     */
    public void setPlazasMaximas(Integer plazasMaximas) {
        this.plazasMaximas = plazasMaximas;
    }

    /**
     * Obtiene las plazas ocupadas
     * @return plazas ocupadas
     */
    public Integer getPlazasOcupadas() {
        return plazasOcupadas;
    }

    public void setPlazasOcupadas(Integer plazasOcupadas) {
    this.plazasOcupadas = plazasOcupadas;
}

    /**
     * Modifica las plazas ocupadas.
     * @param plazasOcupadas nuevas plazas ocupadas
     */
    public void setPlazasReservadas(Integer plazasOcupadas) {
        this.plazasOcupadas = plazasOcupadas;
    }
}