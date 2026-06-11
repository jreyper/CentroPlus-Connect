package es.ies.puerto.centroplus.adapters.mapper;

import es.ies.puerto.centroplus.adapters.out.persistencia.usuario.UsuarioJpaEntity;
import es.ies.puerto.centroplus.domain.model.Usuario;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-11T23:30:06+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.19 (Ubuntu)"
)
@Component
public class UsuarioMapperImpl implements UsuarioMapper {

    @Override
    public Usuario toDomain(UsuarioJpaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Usuario usuario = new Usuario();

        usuario.setId( entity.getId() );
        usuario.setNombre( entity.getNombre() );
        usuario.setDni( entity.getDni() );
        usuario.setEmail( entity.getEmail() );
        usuario.setTelefono( entity.getTelefono() );
        usuario.setTipoUsuario( entity.getTipoUsuario() );

        return usuario;
    }

    @Override
    public UsuarioJpaEntity toEntity(Usuario domain) {
        if ( domain == null ) {
            return null;
        }

        UsuarioJpaEntity usuarioJpaEntity = new UsuarioJpaEntity();

        usuarioJpaEntity.setId( domain.getId() );
        usuarioJpaEntity.setNombre( domain.getNombre() );
        usuarioJpaEntity.setDni( domain.getDni() );
        usuarioJpaEntity.setEmail( domain.getEmail() );
        usuarioJpaEntity.setTelefono( domain.getTelefono() );
        usuarioJpaEntity.setTipoUsuario( domain.getTipoUsuario() );

        return usuarioJpaEntity;
    }
}
