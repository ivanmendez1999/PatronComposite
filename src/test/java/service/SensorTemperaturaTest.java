package service;

import junit.framework.TestCase;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class SensorTemperaturaTest extends TestCase {
    private SensorTemperatura sensor;

    @Before
    public void setUp() throws Exception {
        sensor = new SensorTemperatura( "Horno Industrial", 85.5 );

    }

    @Test
    public void testObtenerValor() {

        assertEquals(
                85.5,
                (Double) sensor.obtenerValor(),
                0.01);
    }

    @Test
    public void testMostrarInformacion() {

        ByteArrayOutputStream salida = new ByteArrayOutputStream();

        System.setOut( new PrintStream(salida) );

        sensor.mostrarInformacion();

        String resultado = salida.toString();

        assertTrue(resultado.contains("Horno Industrial"));
    }
}