package es.ies.puerto.centroplus.adapters.out.persistencia.usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import es.ies.puerto.centroplus.adapters.mapper.UsuarioMapper;
import es.ies.puerto.centroplus.domain.model.Usuario;

/**
 * Componente encargado de gestionar las operaciones de persistencia
 * relacionadas con los usuarios
 * @author jreyper
 * @version 1.0.0
 */
@Component
public class UsuarioPersistenceAdapter {

    private final UsuarioJpaRepository repositorioUsuarios;
    private final UsuarioMapper mapperUsuario;

    /**
     * Inicializa el adaptador con las dependencias necesarias para trabajar 
     * con los datos de usuarios
     * @param repositorioUsuarios repositorio de acceso a datos
     * @param mapperUsuario conversor entre entidades y dominio
     */
    public UsuarioPersistenceAdapter(
            UsuarioJpaRepository repositorioUsuarios,
            UsuarioMapper mapperUsuario) {
        this.repositorioUsuarios = repositorioUsuarios;
        this.mapperUsuario = mapperUsuario;
    }

    /**
     * Recupera todos los usuarios almacenados
     * @return lista de usuarios en formato de dominio
     */
    public List<Usuario> findAll() {
        return repositorioUsuarios.findAll()
            .stream()
            .map(mapperUsuario::toDomain)
            .toList();
    }

    /**
     * Busca un usuario utilizando su identificador
     * @param id identificador del usuario
     * @return usuario encontrado si existe
     */
    public Optional<Usuario> findById(Long id) {
        return repositorioUsuarios.findById(id)
            .map(mapperUsuario::toDomain);
    }

    /**
     * Guarda la información de un usuario en la base de datos
     * @param usuario usuario que se desea almacenar
     * @return usuario persistido
     */
    public Usuario save(Usuario usuario) {

        UsuarioJpaEntity entidad = mapperUsuario.toEntity(usuario);

        UsuarioJpaEntity entidadGuardada =
                repositorioUsuarios.save(entidad);
        return mapperUsuario.toDomain(entidadGuardada);
    }

    /**
     * Comprueba si existe un usuario asociado al identificador indicado
     * @param id identificador a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existsById(Long id) {
        return repositorioUsuarios.existsById(id);
    }

    /**
     * Elimina un usuario utilizando su identificador
     * @param id identificador del usuario
     */
    public void delete(Long id) {
        repositorioUsuarios.deleteById(id);
    }
}