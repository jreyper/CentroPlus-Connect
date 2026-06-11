package es.ies.puerto.modelos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Date;

/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase ReservaTest
 */
public class ReservaTest {

    @Test
    public void constructorVacioTest() {
        Reservas reserva = new Reservas();

        Assertions.assertNull(reserva.getId());
        Assertions.assertNull(reserva.getIdUsuario());
        Assertions.assertNull(reserva.getIdActividad());
        Assertions.assertNull(reserva.getFecha());
        Assertions.assertNull(reserva.getEstado());
    }

    @Test
    public void constructorIdTest() {
        Reservas reserva = new Reservas(1);

        Assertions.assertEquals(1, reserva.getId());
    }

    @Test
    public void getSetIdUsuarioTest() {
        Reservas reserva = new Reservas();

        reserva.setIdUsuario(2);

        Assertions.assertEquals(2, reserva.getIdUsuario());
    }

    @Test
    public void getSetIdActividadTest() {
        Reservas reserva = new Reservas();

        reserva.setIdActividad(3);

        Assertions.assertEquals(3, reserva.getIdActividad());
    }

    @Test
    public void getSetFechaTest() {
        Reservas reserva = new Reservas();
        Date fecha = new Date();

        reserva.setFecha(fecha);

        Assertions.assertEquals(fecha, reserva.getFecha());
    }

    @Test
    public void getSetEstadoTest() {
        Reservas reserva = new Reservas();

        reserva.setEstado("ACTIVA");

        Assertions.assertEquals("ACTIVA", reserva.getEstado());
    }

    @Test
    public void equalsTestFalse() {
        Reservas reserva1 = new Reservas();
        Reservas reserva2 = new Reservas();

        Assertions.assertFalse(reserva1.equals(reserva2));
    }

    @Test
    public void hashCodeTestOk() {
        Reservas reserva = new Reservas();

        Assertions.assertNotNull(reserva.hashCode());
    }
}
