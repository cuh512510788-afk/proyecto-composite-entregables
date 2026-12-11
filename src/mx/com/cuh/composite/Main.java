package mx.com.cuh.composite;

import mx.com.cuh.composite.cliente.EvaluadorEntregables;
import mx.com.cuh.composite.modelo.ElementoEntregable;
import mx.com.cuh.composite.modelo.GrupoEntregables;
import mx.com.cuh.composite.modelo.HojaCodigoJava;
import mx.com.cuh.composite.modelo.HojaDiagramaUml;

public class Main {
    public static void main(String[] args) {
        System.out.println("===================================================================");
        System.out.println("    DEMOSTRACION PATRON COMPOSITE - JERARQUIA DE ENTREGABLES     ");
        System.out.println("===================================================================\n");

        EvaluadorEntregables evaluador = new EvaluadorEntregables();

        // Hojas individuales
        ElementoEntregable hojaCodigoUnica = new HojaCodigoJava(
            "ElementoEntregable.java",
            "mx.com.cuh.composite.modelo",
            2
        );
        ElementoEntregable hojaUmlClases = new HojaDiagramaUml(
            "diagrama_clases.svg",
            "Diagrama de Clases UML",
            2
        );
        ElementoEntregable hojaUmlSecuencia = new HojaDiagramaUml(
            "diagrama_secuencia.svg",
            "Diagrama de Secuencia UML",
            2
        );
        ElementoEntregable hojaCodigoMain = new HojaCodigoJava(
            "Main.java",
            "mx.com.cuh.composite",
            3
        );

        // Subcompuesto de diagramas UML
        GrupoEntregables grupoDiagramas = new GrupoEntregables("Paquete Diagramas UML (docs/uml)");
        grupoDiagramas.agregarComponente(hojaUmlClases);
        grupoDiagramas.agregarComponente(hojaUmlSecuencia);

        // Compuesto principal del proyecto
        GrupoEntregables proyectoCompleto = new GrupoEntregables("Entrega Composite - Proyecto Personal");
        proyectoCompleto.agregarComponente(hojaCodigoMain);
        proyectoCompleto.agregarComponente(grupoDiagramas);

        // 1. Ejecucion directa sobre una hoja
        evaluador.inspeccionar("Operacion sobre una Hoja individual", hojaCodigoUnica);

        // 2. Ejecucion recursiva sobre una estructura compuesta
        evaluador.inspeccionar("Operacion recursiva sobre estructura Compuesta", proyectoCompleto);

        // 3. Demostracion de quitar un hijo del compuesto
        System.out.println("[Actualizacion] Se quita 'diagrama_secuencia.svg' de 'Paquete Diagramas UML'...");
        grupoDiagramas.quitarComponente(hojaUmlSecuencia);
        evaluador.inspeccionar("Estructura Compuesta tras quitar una hoja", proyectoCompleto);
    }
}
