package service;


import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class GrupoMonitoreoTest {

    private GrupoMonitoreo grupo;
    private SensorTemperatura sensor;

    @Before
    public void before() throws Exception{

        grupo = new GrupoMonitoreo( "Producción") ;

        sensor = new SensorTemperatura("Horno", 90);
    }

    @Test
    public void testAgregarComponente() {

        grupo.agregar(sensor);

        assertEquals(1, grupo.obtenerValor());
    }
}