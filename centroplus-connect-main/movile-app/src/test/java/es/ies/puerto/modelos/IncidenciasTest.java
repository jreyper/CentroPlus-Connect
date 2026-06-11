package es.ies.puerto.modelos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Date;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase IncidenciasTest
 */
public class IncidenciasTest {

    @Test
    public void constructorVacioTest() {
        Incidencias incidencia = new Incidencias();

        Assertions.assertNull(incidencia.getId());
        Assertions.assertNull(incidencia.getIdUsuario());
        Assertions.assertNull(incidencia.getAsunto());
        Assertions.assertNull(incidencia.getDescripcion());
        Assertions.assertNull(incidencia.getFecha());
        Assertions.assertNull(incidencia.getEstado());
    }

    @Test
    public void constructorIdTest() {
        Incidencias incidencia = new Incidencias(1);

        Assertions.assertEquals(1, incidencia.getId());
    }

    @Test
    public void getSetIdUsuarioTest() {
        Incidencias incidencia = new Incidencias();

        incidencia.setIdUsuario(1);

        Assertions.assertEquals(1, incidencia.getIdUsuario());
    }

    @Test
    public void getSetAsuntoTest() {
        Incidencias incidencia = new Incidencias();

        incidencia.setAsunto("Prueba");

        Assertions.assertEquals("Prueba", incidencia.getAsunto());
    }

    @Test
    public void getSetDescripcionTest() {
        Incidencias incidencia = new Incidencias();

        incidencia.setDescripcion("Descripcion");

        Assertions.assertEquals("Descripcion", incidencia.getDescripcion());
    }

    @Test
    public void getSetFechaTest() {
        Incidencias incidencia = new Incidencias();
        Date fecha = new Date();

        incidencia.setFecha(fecha);

        Assertions.assertEquals(fecha, incidencia.getFecha());
    }

    @Test
    public void getSetEstadoTest() {
        Incidencias incidencia = new Incidencias();

        incidencia.setEstado("ABIERTA");

        Assertions.assertEquals("ABIERTA", incidencia.getEstado());
    }

    @Test
    public void equalsTestFalse() {
        Incidencias incidencia1 = new Incidencias();
        Incidencias incidencia2 = new Incidencias();

        Assertions.assertFalse(incidencia1.equals(incidencia2));
    }

    @Test
    public void hashCodeTestOk() {
        Incidencias incidencia = new Incidencias();

        Assertions.assertNotNull(incidencia.hashCode());
    }
}
