package mx.com.cuh.composite.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Compuesto (Composite) que agrupa componentes (hojas u otros compuestos),
 * permite agregar y quitar hijos y recorre la jerarquia de forma recursiva.
 */
public class GrupoEntregables implements ElementoEntregable {
    private final String nombre;
    private final List<ElementoEntregable> hijos = new ArrayList<>();

    public GrupoEntregables(String nombre) {
        this.nombre = nombre;
    }

    public void agregarComponente(ElementoEntregable componente) {
        if (componente != null) {
            hijos.add(componente);
        }
    }

    public void quitarComponente(ElementoEntregable componente) {
        hijos.remove(componente);
    }

    public List<ElementoEntregable> getHijos() {
        return Collections.unmodifiableList(hijos);
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public int calcularHorasEstimadas() {
        int total = 0;
        for (ElementoEntregable hijo : hijos) {
            total += hijo.calcularHorasEstimadas();
        }
        return total;
    }

    @Override
    public void mostrarEstructura(String sangria) {
        System.out.println(sangria + "+ [Compuesto: Grupo] " + nombre
                + " (total acumulado: " + calcularHorasEstimadas() + " h)");
        for (ElementoEntregable hijo : hijos) {
            hijo.mostrarEstructura(sangria + "    ");
        }
    }
}
