package es.ies.puerto.centroplus.adapters.in.api.usuario;

/**
 * Clase utilizada para recibir los datos de un usuario.
 * @author jreyper
 * @version 1.0.0
 */
public class UsuarioRequest {

    private String nombre;
    private String dni;
    private String email;
    private String telefono;
    private String tipoUsuario;

    /**
     * Constructor vacío
     */
    public UsuarioRequest() {}

    /**
     * Obtiene el nombre del usuario
     * @return nombre del usuario
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el documento de identidad del usuario
     * @return DNI del usuario
     */
    public String getDni() {
        return dni;
    }

    /**
     * Recupera el correo electrónico registrado
     * @return dirección de correo electrónico
     */
    public String getEmail() {
        return email;
    }

    /**
     * Obtiene el número de contacto del usuario
     * @return teléfono del usuario
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Devuelve la categoría o rol asignado al usuario
     * @return tipo de usuario
     */
    public String getTipoUsuario() {
        return tipoUsuario;
    }

    /**
     * Actualiza el nombre del usuario
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Modifica el documento de identidad
     * @param dni nuevo DNI
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * Actualiza el correo electrónico
     * @param email nueva dirección de correo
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
     * Cambia el tipo de usuario asignado
     * @param tipoUsuario nuevo tipo de usuario
     */
    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
}