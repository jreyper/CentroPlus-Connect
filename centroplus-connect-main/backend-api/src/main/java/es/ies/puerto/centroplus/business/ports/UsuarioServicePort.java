package es.ies.puerto.centroplus.business.ports;
import es.ies.puerto.centroplus.domain.model.Usuario;
import java.util.List;
import java.util.Optional;
/**
 * Contrato que recoge las operaciones disponibles para la administración de usuarios
 * @author jreyper
 * @version 1.0.0
 */
public interface UsuarioServicePort {
    /**
     * Recupera todos los usuarios almacenados.
     * @return listado de usuarios
     */
    List<Usuario> findAll();
    /**
     * Busca un usuario mediante su identificador.
     * @param id identificador del usuario
     * @return usuario encontrado si existe
     */
    Optional<Usuario> findById(Long id);
    /**
     * Registra un nuevo usuario.
     * @param usuario usuario a almacenar
     * @return usuario persistido
     */
    Usuario save(Usuario usuario);
    /**
     * Actualiza la información de un usuario existente.
     * @param id identificador del usuario
     * @param usuario datos modificados
     * @return usuario actualizado cuando exista
     */
    Optional<Usuario> update(Long id, Usuario usuario);
    /**
     * Elimina un usuario utilizando su identificador.
     * @param id identificador del usuario
     * @return true si la operación se completa correctamente
     */
    boolean delete(Long id);
}