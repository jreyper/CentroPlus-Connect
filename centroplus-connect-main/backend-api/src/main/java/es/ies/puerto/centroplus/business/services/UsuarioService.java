package es.ies.puerto.centroplus.business.services;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import es.ies.puerto.centroplus.adapters.out.persistencia.usuario.UsuarioPersistenceAdapter;
import es.ies.puerto.centroplus.business.ports.UsuarioServicePort;
import es.ies.puerto.centroplus.domain.model.Usuario;
/**
 * Servicio responsable de la gestión y mantenimiento de usuarios
 * @author jreyper
 * @version 1.0.0
 */
@Service
public class UsuarioService implements UsuarioServicePort {
    private final UsuarioPersistenceAdapter adaptadorUsuarios;
    /**
     * Crea una instancia del servicio utilizando el adaptador de persistencia.
     * @param adaptadorUsuarios componente encargado del acceso a datos
     */
    public UsuarioService(UsuarioPersistenceAdapter adaptadorUsuarios) {
        this.adaptadorUsuarios = adaptadorUsuarios;
    }
    @Override
    public List<Usuario> findAll() {
        return adaptadorUsuarios.findAll();
    }
    @Override
    public Optional<Usuario> findById(Long id) {
        return adaptadorUsuarios.findById(id);
    }
    @Override
    public Usuario save(Usuario usuario) {
        return adaptadorUsuarios.save(usuario);
    }
    @Override
    public Optional<Usuario> update(Long id, Usuario usuario) {
        Optional<Usuario> usuarioLocalizado = adaptadorUsuarios.findById(id);
        if (usuarioLocalizado.isEmpty()) {
            return Optional.empty();
        }
        usuario.setId(id);
        Usuario usuarioGuardado = adaptadorUsuarios.save(usuario);
        return Optional.of(usuarioGuardado);
    }
    @Override
    public boolean delete(Long id) {
        if (!adaptadorUsuarios.existsById(id)) {
            return false;
        }
        adaptadorUsuarios.delete(id);
        return true;
    }
}