# Java Avanzado: Reflection y Genéricos

Este repositorio contiene la resolución de ejercicios prácticos de la asignatura **Desarrollo de Software** (UTN FRM), enfocados en la metaprogramación y la flexibilidad de tipos en Java.

## 📋 Descripción del Proyecto

El objetivo es explorar características avanzadas del lenguaje que permiten crear código más reutilizable y dinámico, fundamentales para entender cómo funcionan los frameworks modernos (como Spring o Hibernate) por debajo.

### 🚀 Funcionalidades Implementadas

#### 1. Genéricos (Generics)
Se implementaron soluciones para la seguridad de tipos (Type Safety) y reutilización de código:
- **Clases Genéricas (`Caja<T>`):** Contenedores capaces de almacenar cualquier tipo de objeto asignado en tiempo de compilación, evitando errores de casting (`ClassCastException`).
- **Métodos Genéricos:** Algoritmos polimórficos capaces de procesar listas de diferentes tipos de datos sin duplicar lógica.

#### 2. Introspección (Reflection)
Se utilizó la API de Reflection para manipular clases en tiempo de ejecución:
- **Instanciación Dinámica:** Creación de objetos `Persona` sin utilizar el operador `new`, accediendo a sus constructores mediante `Class`.
- **Violación de Encapsulamiento:** Acceso y modificación de atributos `private` en tiempo de ejecución utilizando `Field.setAccessible(true)`.
- **Invocación Dinámica:** Ejecución de métodos específicos (`saludar` y `toString`) mediante su nombre utilizando `Method.invoke()`.

## 🛠️ Tecnologías

- **Lenguaje:** Java
- **API:** `java.lang.reflect`, Java Generics.

## 📌 Conclusiones de Aprendizaje

- Cómo los Genéricos trasladan los errores de tipos del tiempo de ejecución al tiempo de compilación.
- El poder de Reflection para construir herramientas flexibles, entendiendo también sus riesgos sobre el rendimiento y la seguridad del encapsulamiento.

---
*Desarrollado por [Fernando Martinez] - Estudiante de Ingeniería en Sistemas de Información, UTN FRM.*
