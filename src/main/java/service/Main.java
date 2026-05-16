package service;

public class Main {

    public static void main(String[] args) {

        SensorTemperatura sensor1 =
                new SensorTemperatura( "Horno Industrial", 85.5) ;

        SensorPresion sensor2 =
                new SensorPresion( "Tubería Principal", 120.3 );

        GrupoMonitoreo grupoPrincipal = new GrupoMonitoreo( "Área de Producción" );

        grupoPrincipal.agregar( sensor1 );
        grupoPrincipal.agregar( sensor2 );

        grupoPrincipal.mostrarInformacion();
    }
}
