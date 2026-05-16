package service;

import lombok.ToString;

@ToString
public class SensorTemperatura extends ComponenteMonitoreo{

    private double temperatura;

    public SensorTemperatura(String nombre, double temperatura) {
        super(nombre);
        this.temperatura = temperatura;
    }

    @Override
    public Object obtenerValor() {
        return temperatura;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println(
                "Sensor de temperatura: "
                        + getNombre()
                        + " | Valor: "
                        + temperatura
                        + " °C");
    }
}
