package mx.com.cuh.composite.cliente;

import mx.com.cuh.composite.modelo.ElementoEntregable;

/**
 * Cliente que ejecuta las mismas operaciones sobre una hoja individual
 * y sobre una estructura compuesta sin distinguir sus tipos concretos.
 */
public class EvaluadorEntregables {

    public void inspeccionar(String etiqueta, ElementoEntregable elemento) {
        System.out.println("=== " + etiqueta + " ===");
        elemento.mostrarEstructura("  ");
        System.out.println("  Horas totales reportadas para '" + elemento.getNombre()
                + "': " + elemento.calcularHorasEstimadas() + " h");
        System.out.println();
    }
}
