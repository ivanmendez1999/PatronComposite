package service;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public abstract class ComponenteMonitoreo {

    private String nombre;

    public ComponenteMonitoreo( String nombre ) {
        this.nombre = nombre;
    }

    public abstract Object obtenerValor();

    public abstract void mostrarInformacion();

    public void agregar(ComponenteMonitoreo componente) {

        throw new UnsupportedOperationException(
                "No se puede agregar componentes");
    }

    public void eliminar(ComponenteMonitoreo componente) {

        throw new UnsupportedOperationException(
                "No se puede eliminar componentes");
    }
}
