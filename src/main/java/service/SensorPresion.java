package service;

import lombok.ToString;

@ToString
public class SensorPresion extends ComponenteMonitoreo{

    private double presion;

    public SensorPresion( String nombre, double presion ) {
        super(nombre);
        this.presion = presion;
    }

    @Override
    public Object obtenerValor() {
        return presion;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println(
                "Sensor de presión: "
                        + getNombre()
                        + " | Valor: "
                        + presion
                        + " PSI");
    }
}
