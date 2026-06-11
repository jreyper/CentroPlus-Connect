package es.ies.puerto.utils;
import es.ies.puerto.modelos.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Date;
/**
 * @author jreyper
 * @version 1.0.0
 * 
 *Clase ValidacionesTest
 */
public class ValidacionesTest {

    @Test
    public void esCadenaValidaTest() {
        Assertions.assertTrue(Validaciones.esCadenaValida("Hola"));
        Assertions.assertFalse(Validaciones.esCadenaValida(""));
        Assertions.assertFalse(Validaciones.esCadenaValida(null));
    }

    @Test
    public void esIntegerValidoTest() {
        Assertions.assertTrue(Validaciones.esIntegerValido(1));
        Assertions.assertFalse(Validaciones.esIntegerValido(0));
        Assertions.assertFalse(Validaciones.esIntegerValido(null));
    }

    @Test
    public void esDoubleValidoTest() {
        Assertions.assertTrue(Validaciones.esDoubleValido(1.0));
        Assertions.assertFalse(Validaciones.esDoubleValido(0.0));
        Assertions.assertFalse(Validaciones.esDoubleValido(null));
    }

    @Test
    public void esDniValidoTest() {
        Assertions.assertTrue(Validaciones.esDniValido("12345678A"));
        Assertions.assertFalse(Validaciones.esDniValido("123"));
    }

    @Test
    public void esEmailValidoTest() {
        Assertions.assertTrue(Validaciones.esEmailValido("test@test.com"));
        Assertions.assertFalse(Validaciones.esEmailValido("correo"));
    }

    @Test
    public void esTelefonoValidoTest() {
        Assertions.assertTrue(Validaciones.esTelefonoValido("666555444"));
        Assertions.assertFalse(Validaciones.esTelefonoValido("123"));
    }

    @Test
    public void esTipoUsuarioValidoTest() {
        Assertions.assertTrue(Validaciones.esTipoUsuarioValido("ALUMNO"));
        Assertions.assertFalse(Validaciones.esTipoUsuarioValido("OTRO"));
    }

    @Test
    public void esTipoActividadValidaTest() {
        Assertions.assertTrue(Validaciones.esTipoActividadValida("DEPORTIVA"));
        Assertions.assertTrue(Validaciones.esTipoActividadValida("ACADEMICA"));
        Assertions.assertFalse(Validaciones.esTipoActividadValida("DEPORTE"));
    }

    @Test
    public void esFechaValidaTest() {
        Assertions.assertTrue(Validaciones.esFechaValida(new Date()));
        Assertions.assertFalse(Validaciones.esFechaValida(null));
    }

    @Test
    public void esEstadoReservaValidoTest() {
        Assertions.assertTrue(Validaciones.esEstadoReservaValido("ACTIVA"));
        Assertions.assertTrue(Validaciones.esEstadoReservaValido("CANCELADA"));
        Assertions.assertFalse(Validaciones.esEstadoReservaValido("OTRO"));
    }

    @Test
    public void esEstadoIncidenciaValidoTest() {
        Assertions.assertTrue(Validaciones.esEstadoIncidenciaValido("ABIERTA"));
        Assertions.assertTrue(Validaciones.esEstadoIncidenciaValido("EN_PROCESO"));
        Assertions.assertTrue(Validaciones.esEstadoIncidenciaValido("CERRADA"));
        Assertions.assertFalse(Validaciones.esEstadoIncidenciaValido("OTRO"));
    }

    @Test
    public void esUsuarioValidoTest() {

        Usuarios usuario = new Usuarios(
                1,
                "Juan",
                "12345678A",
                "juan@test.com",
                "666555444",
                "ALUMNO");

        Assertions.assertTrue(Validaciones.esUsuarioValido(usuario));

        usuario.setEmail("correo");

        Assertions.assertFalse(Validaciones.esUsuarioValido(usuario));
    }

    @Test
    public void esActividadValidaTest() {

        Actividades actividad = new Actividades(
                1,
                "Yoga",
                "DEPORTIVA",
                60,
                20.0,
                20,
                5);

        Assertions.assertTrue(Validaciones.esActividadValida(actividad));

        actividad.setTipoActividad("DEPORTE");

        Assertions.assertFalse(Validaciones.esActividadValida(actividad));
    }

    @Test
    public void esReservaValidaTest() {

        Reservas reserva = new Reservas(
                1,
                1,
                1,
                new Date(),
                "ACTIVA");

        Assertions.assertTrue(Validaciones.esReservaValida(reserva));

        reserva.setEstado("OTRO");

        Assertions.assertFalse(Validaciones.esReservaValida(reserva));
    }

    @Test
    public void esIncidenciaValidaTest() {

        Incidencias incidencia = new Incidencias(
                1,
                1,
                "Asunto",
                "Descripcion",
                new Date(),
                "ABIERTA");

        Assertions.assertTrue(Validaciones.esIncidenciaValida(incidencia));

        incidencia.setEstado("OTRO");

        Assertions.assertFalse(Validaciones.esIncidenciaValida(incidencia));
    }
}