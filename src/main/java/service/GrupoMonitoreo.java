package service;

import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@ToString
public class GrupoMonitoreo extends ComponenteMonitoreo{

    private List<ComponenteMonitoreo> componentes;

    public GrupoMonitoreo( String nombre ) {
        super( nombre );
        componentes = new ArrayList<>();
    }

    @Override
    public void agregar(
            ComponenteMonitoreo componente) {

        componentes.add(componente);
    }

    @Override
    public void eliminar(
            ComponenteMonitoreo componente) {

        componentes.remove(componente);
    }

    @Override
    public Object obtenerValor() {

        if (componentes.isEmpty()) {

            throw new IllegalStateException(
                    "El grupo está vacío");
        }

        return componentes.size();
    }

    @Override
    public void mostrarInformacion() {

        System.out.println(
                "\nGrupo de monitoreo: "
                        + getNombre());

        for (ComponenteMonitoreo componente
                : componentes) {

            componente.mostrarInformacion();
        }
    }
}
