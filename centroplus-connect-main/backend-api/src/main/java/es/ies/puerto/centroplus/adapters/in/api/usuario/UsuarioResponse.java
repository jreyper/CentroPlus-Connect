package es.ies.puerto.centroplus.adapters.in.api.usuario;

/**
 * Clase encargada de devolver la información de un usuario
 * @author jreyper
 * @version 1.0.0
 */
public class UsuarioResponse {

    private Long id;
    private String nombre;
    private String dni;
    private String email;
    private String telefono;
    private String tipoUsuario;

    /**
     * Constructor vacío
     */
    public UsuarioResponse() {}

    /**
     * Constructor que inicializa todos los datos del usuario
     * @param id identificador del usuario
     * @param nombre nombre completo
     * @param dni documento de identidad
     * @param email correo electrónico
     * @param telefono número de teléfono
     * @param tipoUsuario categoría o tipo de usuario
     */
    public UsuarioResponse(Long id, String nombre, String dni,
        String email, String telefono, String tipoUsuario) {
        this.id = id;
        this.nombre = nombre;
        this.dni = dni;
        this.email = email;
        this.telefono = telefono;
        this.tipoUsuario = tipoUsuario;
    }

    /**
     * Obtiene el identificador del usuario
     * @return identificador único
     */
    public Long getId() {
        return id;
    }

    /**
     * Devuelve el nombre del usuario
     * @return nombre del usuario
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Recupera el DNI asociado al usuario
     * @return DNI registrado
     */
    public String getDni() {
        return dni;
    }

    /**
     * Obtiene la dirección de correo electrónico
     * @return correo electrónico
     */
    public String getEmail() {
        return email;
    }

    /**
     * Devuelve el número de teléfono del usuario
     * @return teléfono de contacto
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Obtiene el tipo de usuario asignado
     * @return tipo de usuario
     */
    public String getTipoUsuario() {
        return tipoUsuario;
    }

    /**
     * Actualiza el identificador del usuario
     * @param id nuevo identificador
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Modifica el nombre del usuario
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Actualiza el documento de identidad
     * @param dni nuevo DNI
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * Cambia la dirección de correo electrónico
     * @param email nuevo correo
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Modifica el número de teléfono
     * @param telefono nuevo teléfono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Actualiza la categoría del usuario
     * @param tipoUsuario nuevo tipo de usuario
     */
    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
}