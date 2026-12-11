# Jerarquía de Entregables del Proyecto — Patrón Composite

## 1. Problema y Caso de Uso
En mi proyecto personal de ingeniería de software, un entregable o paquete de trabajo puede estar formado por elementos individuales (como una clase Java o un diagrama UML en `.svg`) o por grupos jerárquicos que contienen otros elementos y subgrupos (como un paquete de diagramas UML dentro de la entrega completa del proyecto). Si el cliente debe tratar de forma distinta cada hoja y cada contenedor anidado, el código de cálculo y recorrido se duplica y se complica.

Este proyecto implementa en Java el patrón estructural **Composite** mediante `ElementoEntregable` (componente común), `HojaCodigoJava` y `HojaDiagramaUml` (hojas), y `GrupoEntregables` (compuesto que agrega/quita hijos y recorre recursivamente).

---

## 2. Patrón Aplicado: Roles y Riesgo de la Interfaz Uniforme

### Roles del Patrón
* **Componente (`ElementoEntregable`):** Define las operaciones comunes (`getNombre`, `calcularHorasEstimadas`, `mostrarEstructura`) que el cliente ejecuta uniformemente sobre hojas y compuestos.
* **Hoja (`HojaCodigoJava`, `HojaDiagramaUml`):** Representa elementos terminales sin hijos que ejecutan directamente la operación sobre sí mismos.
* **Compuesto (`GrupoEntregables`):** Almacena una colección de `ElementoEntregable`, expone `agregarComponente` y `quitarComponente`, y delega recursivamente a cada hijo para acumular horas y mostrar la jerarquía.

### Cuándo la Interfaz Uniforme Puede Ocultar Diferencias Entre Ambos
* Exponer una interfaz común permite tratar hojas y compuestos por igual, pero puede ocultar que **solo los compuestos tienen hijos** o que ciertas operaciones (como `agregarComponente` o `quitarComponente` si se pusieran en la interfaz base) carecen de sentido semántico en una hoja.
* Si el cliente olvida distinguir o necesita verificar comportamientos específicos de contenedor (por ejemplo, inspeccionar la lista de hijos), una interfaz excesivamente uniforme puede hacer menos evidentes las diferencias estructurales entre un elemento terminal y un grupo.

---

## 3. Estructura de Carpetas
```text
proyecto-composite-entregables/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/
    └── mx/com/cuh/composite/
        ├── Main.java
        ├── cliente/
        │   └── EvaluadorEntregables.java
        └── modelo/
            ├── ElementoEntregable.java
            ├── GrupoEntregables.java
            ├── HojaCodigoJava.java
            └── HojaDiagramaUml.java
```

---

## 4. Requisitos e Instrucciones de Ejecución
* **Requisitos:** Java Development Kit (JDK) 17 o superior. Sin dependencias externas.

### Compilación y Ejecución (Linux / macOS / Git Bash)
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out mx.com.cuh.composite.Main
```

### Compilación y Ejecución (Windows PowerShell)
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } > sources.txt
javac -d out "@sources.txt"
java -cp out mx.com.cuh.composite.Main
```
