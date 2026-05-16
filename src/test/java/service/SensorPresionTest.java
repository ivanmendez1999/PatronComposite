package service;

import junit.framework.TestCase;
import org.junit.Before;
import org.junit.Test;

public class SensorPresionTest extends TestCase {

    private SensorPresion sensor;

    @Before
    public void before() throws Exception {

        sensor = new SensorPresion( "Tubería Principal", 120.0 );
    }

    @Test
    public void testObtenerValor() {

        assertEquals(120.0, (Double) sensor.obtenerValor(), 0.01);
    }
}