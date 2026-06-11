package es.ies.puerto.modelos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase UsuarioTest
 */
public class UsuarioTest {

    @Test
    public void constructorVacioTest() {
        Usuarios usuario = new Usuarios();

        Assertions.assertNull(usuario.getId());
        Assertions.assertNull(usuario.getNombre());
        Assertions.assertNull(usuario.getDni());
        Assertions.assertNull(usuario.getEmail());
        Assertions.assertNull(usuario.getTelefono());
        Assertions.assertNull(usuario.getTipoUsuario());
    }

    @Test
    public void getSetIdTest() {
        Usuarios usuario = new Usuarios();
        usuario.setId(1);

        Assertions.assertEquals(1, usuario.getId());
    }

    @Test
    public void getSetNombreTest() {
        Usuarios usuario = new Usuarios();
        usuario.setNombre("Juan");

        Assertions.assertEquals("Juan", usuario.getNombre());
    }

    @Test
    public void getSetDniTest() {
        Usuarios usuario = new Usuarios();
        usuario.setDni("12345678A");

        Assertions.assertEquals("12345678A", usuario.getDni());
    }

    @Test
    public void getSetEmailTest() {
        Usuarios usuario = new Usuarios();
        usuario.setEmail("test@test.com");

        Assertions.assertEquals("test@test.com", usuario.getEmail());
    }

    @Test
    public void getSetTelefonoTest() {
        Usuarios usuario = new Usuarios();
        usuario.setTelefono("666555444");

        Assertions.assertEquals("666555444", usuario.getTelefono());
    }

    @Test
    public void getSetTipoUsuarioTest() {
        Usuarios usuario = new Usuarios();
        usuario.setTipoUsuario("ALUMNO");

        Assertions.assertEquals("ALUMNO", usuario.getTipoUsuario());
    }

    @Test
    public void equalsTestFalse() {
        Usuarios usuario1 = new Usuarios();
        Usuarios usuario2 = new Usuarios();

        Assertions.assertFalse(usuario1.equals(usuario2));
    }

    @Test
    public void hashCodeTestOk() {
        Usuarios usuario = new Usuarios();

        Assertions.assertNotNull(usuario.hashCode());
    }
}
