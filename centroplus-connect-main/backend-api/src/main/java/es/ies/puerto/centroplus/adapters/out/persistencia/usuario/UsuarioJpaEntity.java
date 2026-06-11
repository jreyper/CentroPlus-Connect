package es.ies.puerto.centroplus.adapters.out.persistencia.usuario;
import jakarta.persistence.*;

/**
 * Entidad JPA utilizada para almacenar la información de los usuarios
 * dentro de la base de datos
 * @author jreyper
 * @version 1.0.0
 */
@Entity
@Table(name = "usuarios")
public class UsuarioJpaEntity {

    /**
     * Clave primaria generada automáticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre") // Nombre asociado al usuario
    private String nombre;

    @Column(name = "dni") // Documento identificativo
    private String dni;

    @Column(name = "email") // Dirección de correo electrónico
    private String email;

    @Column(name = "telefono") // Número de contacto
    private String telefono;

    @Column(name = "tipo_usuario") // Categoría del usuario
    private String tipoUsuario;

    /**
     * Constructor vacío necesario para la gestión de entidades JPA.
     */
    public UsuarioJpaEntity() {}

    /**
     * Obtiene el identificador del usuario
     * @return identificador único
     */
    public Long getId() {
        return id;
    }

    /**
     * Recupera el nombre almacenado
     * @return nombre del usuario
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el documento de identidad registrado
     * @return DNI del usuario
     */
    public String getDni() {
        return dni;
    }

    /**
     * Obtiene la dirección de correo asociada
     * @return correo electrónico
     */
    public String getEmail() {
        return email;
    }

    /**
     * Recupera el número de teléfono del usuario
     * @return teléfono de contacto
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Devuelve el tipo asignado al usuario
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
     * Modifica el nombre registrado
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Actualiza el documento identificativo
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
     * Establece un nuevo número de teléfono
     * @param telefono nuevo teléfono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Modifica la categoría asignada al usuario
     * @param tipoUsuario nuevo tipo de usuario
     */
    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
}