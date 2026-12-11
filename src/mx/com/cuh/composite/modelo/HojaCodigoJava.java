package mx.com.cuh.composite.modelo;

/**
 * Hoja (Leaf) que representa un modulo de codigo Java ejecutable sin hijos.
 */
public class HojaCodigoJava implements ElementoEntregable {
    private final String nombre;
    private final String paquete;
    private final int horasEstimadas;

    public HojaCodigoJava(String nombre, String paquete, int horasEstimadas) {
        this.nombre = nombre;
        this.paquete = paquete;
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
        System.out.println(sangria + "[Hoja: Codigo Java] " + nombre
                + " (paquete: " + paquete + ") -> " + horasEstimadas + " h");
    }
}
