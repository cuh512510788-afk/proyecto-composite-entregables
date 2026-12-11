package mx.com.cuh.composite.modelo;

/**
 * Componente (Component) del patron Composite.
 * Define las operaciones comunes que el cliente ejecuta sobre hojas y compuestos.
 */
public interface ElementoEntregable {
    String getNombre();
    int calcularHorasEstimadas();
    void mostrarEstructura(String sangria);
}
