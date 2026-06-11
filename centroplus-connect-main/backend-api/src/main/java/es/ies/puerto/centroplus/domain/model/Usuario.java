package es.ies.puerto.centroplus.domain.model;

/**
 * Modelo que representa la información de un usuario dentro de la aplicación
 * @author jreyper
 * @version 1.0.0
 */
public class Usuario {
    private Long id;
    private String nombre;
    private String dni;
    private String email;
    private String telefono;
    private String tipoUsuario;

    /**
     * Constructor vacío
     */
    public Usuario() {}

    /**
     * Inicializa un usuario con todos sus atributos.
     * @param id identificador del usuario
     * @param nombre nombre completo
     * @param dni documento identificativo
     * @param email dirección de correo electrónico
     * @param telefono número de contacto
     * @param tipoUsuario categoría asignada al usuario
     */
    public Usuario(Long id, String nombre, String dni, String email, String telefono, String tipoUsuario) {
        this.id = id;
        this.nombre = nombre;
        this.dni = dni;
        this.email = email;
        this.telefono = telefono;
        this.tipoUsuario = tipoUsuario;
    }

    /**
     * Obtiene el identificador del usuario.
     * @return id del usuario
     */
    public Long getId() {
        return id;
    }

    /**
     * Recupera el nombre del usuario.
     * @return nombre registrado
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el documento de identidad asociado.
     * @return DNI del usuario
     */
    public String getDni() {
        return dni;
    }

    /**
     * Obtiene el correo electrónico almacenado.
     * @return dirección de correo
     */
    public String getEmail() {
        return email;
    }

    /**
     * Recupera el número de teléfono registrado.
     * @return teléfono del usuario
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Devuelve el rol o categoría asignada al usuario.
     * @return tipo de usuario
     */
    public String getTipoUsuario() {
        return tipoUsuario;
    }

    /**
     * Actualiza el identificador del usuario.
     * @param id nuevo identificador
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Modifica el nombre almacenado.
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Cambia el documento identificativo del usuario.
     * @param dni nuevo DNI
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * Actualiza la dirección de correo electrónico.
     * @param email nuevo correo
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Establece un nuevo número de teléfono.
     * @param telefono nuevo teléfono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Modifica el tipo asignado al usuario.
     * @param tipoUsuario nueva categoría
     */
    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
}