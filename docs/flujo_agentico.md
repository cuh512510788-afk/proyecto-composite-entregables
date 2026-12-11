# Documentación del Flujo Agéntico de Desarrollo

## 1. Objetivo
Diseñar, implementar, modelar y documentar en Java una jerarquía de entregables aplicando el patrón estructural **Composite** para tratar hojas y estructuras compuestas de forma recursiva mediante una interfaz común, cumpliendo con los criterios de aceptación y entregables en español.

## 2. Entradas
* Caso de uso: jerarquía de entregables de proyecto personal con hojas (`HojaCodigoJava`, `HojaDiagramaUml`) y compuesto (`GrupoEntregables`) con recorrido recursivo.
* Criterios de aceptación: interfaz/clase común para clientes, hojas sin hijos y compuesto con agregar/quitar hijos, ejecución de la misma operación sobre hoja y compuesto mostrando resultado recursivo, y explicación en `README.md` de los roles y cuándo la interfaz uniforme oculta diferencias.
* Restricciones de formato: código Java en español, diagramas UML exclusivamente en `.svg` dentro de `docs/uml/`, infografía en `.pdf` y documentación del flujo agéntico.

## 3. Pasos del Flujo de Trabajo
1. **Modelado jerárquico:** Definición de `ElementoEntregable`, `HojaCodigoJava`, `HojaDiagramaUml` y `GrupoEntregables`.
2. **Implementación en Java:** Codificación de las clases de modelo, `EvaluadorEntregables` y `Main`.
3. **Diagramación UML en SVG:** Generación de `docs/uml/diagrama_clases.svg` y `docs/uml/diagrama_secuencia.svg`.
4. **Documentación e infografía:** Redacción de `README.md`, `docs/flujo_agentico.md` y creación de `docs/infografia_patron.pdf`.
5. **Verificación:** Revisión de compilación, recorrido recursivo, remoción de hijos y control de formatos.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA (Gemini):** Diseño de arquitectura Composite, redacción de código Java y documentación técnica, y generación de diagramas SVG.
* **Entorno Python (`reportlab` / `zipfile`):** Creación de `docs/infografia_patron.pdf` y empaquetado del proyecto en `.zip`.
* **JDK (`javac` / `java`):** Compilación y verificación de ejecución en consola.

## 5. Archivos Generados
* `src/mx/com/cuh/composite/Main.java`
* `src/mx/com/cuh/composite/modelo/ElementoEntregable.java`
* `src/mx/com/cuh/composite/modelo/HojaCodigoJava.java`
* `src/mx/com/cuh/composite/modelo/HojaDiagramaUml.java`
* `src/mx/com/cuh/composite/modelo/GrupoEntregables.java`
* `src/mx/com/cuh/composite/cliente/EvaluadorEntregables.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana
* **Verificación de roles:** Se comprobó que `ElementoEntregable` unifica la interfaz, las hojas no contienen hijos y `GrupoEntregables` permite agregar/quitar hijos y recorrer recursivamente.
* **Comprobación de ejecución:** Se verificó la inspección de una hoja individual, el cálculo recursivo sobre el compuesto y la actualización tras quitar un hijo.
* **Revisión de entregables:** Se confirmó que los diagramas UML estén en `.svg`, la infografía en `.pdf` y los nombres/mensajes en español.
