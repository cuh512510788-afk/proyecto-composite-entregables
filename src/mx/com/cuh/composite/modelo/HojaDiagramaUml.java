package mx.com.cuh.composite.modelo;

/**
 * Hoja (Leaf) que representa un diagrama UML en formato SVG sin hijos.
 */
public class HojaDiagramaUml implements ElementoEntregable {
    private final String nombre;
    private final String tipoDiagrama;
    private final int horasEstimadas;

    public HojaDiagramaUml(String nombre, String tipoDiagrama, int horasEstimadas) {
        this.nombre = nombre;
        this.tipoDiagrama = tipoDiagrama;
        this.horasEstimadas = horasEstimadas;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public int calcularHorasEstimadas() {
        return horasEstimadas;
    }

    @Override
    public void mostrarEstructura(String sangria) {
        System.out.println(sangria + "[Hoja: Diagrama UML .svg] " + nombre
                + " (" + tipoDiagrama + ") -> " + horasEstimadas + " h");
    }
}
