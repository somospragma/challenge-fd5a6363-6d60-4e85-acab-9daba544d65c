# Aplicación Práctica de BDD, TDD y DDD en un Microservicio

El objetivo de este reto es desarrollar un microservicio que utilice técnicas de BDD (Behavior-Driven Development), TDD (Test-Driven Development) y DDD (Domain-Driven Design) para gestionar pedidos en una tienda en línea. El sistema debe permitir la creación, modificación y cancelación de pedidos, asegurando la integridad y consistencia de los datos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Técnicas de desarrollo BDD, TDD y DDD |
| **Nivel** | junior-l3 |
| **Tipo** | mixed |
| **Tiempo estimado** | 8-10 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Definición de Comportamientos

**Objetivo:** Identificar y documentar los comportamientos esperados del sistema.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identifica los comportamientos clave del sistema relacionados con la gestión de pedidos.
- Documenta estos comportamientos utilizando lenguaje de negocio claro y conciso.

**Entregable:** Documentación de comportamientos del sistema.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en términos de lo que el usuario final espera del sistema.
- Utiliza lenguaje accesible para stakeholders no técnicos.

</details>

### Fase 2: Desarrollo Guiado por Pruebas

**Objetivo:** Implementar funcionalidades del sistema utilizando TDD.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Escribe pruebas unitarias para cada funcionalidad relacionada con la gestión de pedidos.
- Implementa el código necesario para pasar las pruebas, siguiendo el ciclo rojo-verde-refactor.

**Entregable:** Código funcional que pasa todas las pruebas unitarias.

<details>
<summary>Pistas de conocimiento</summary>

- Prioriza la simplicidad y la claridad en tus pruebas.
- Recuerda refactorizar tu código después de pasar las pruebas.

</details>

### Fase 3: Diseño Guiado por el Dominio

**Objetivo:** Aplicar principios de DDD para modelar el dominio de gestión de pedidos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Identifica los agregados, entidades, valores y servicios del dominio.
- Modela las relaciones y responsabilidades de cada elemento del dominio.
- Aplica patrones de DDD para garantizar la consistencia y claridad del modelo.

**Entregable:** Modelo de dominio documentado y código que refleja este modelo.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en términos de conceptos del negocio, no solo en términos técnicos.
- Utiliza patrones de DDD para resolver problemas de modelado complejos.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son los agregados en el contexto de DDD y por qué son importantes?
- **paraQueSirve**: ¿Cómo te ayudaron las pruebas unitarias a mejorar el diseño del sistema en la fase 2?
- **comoSeUsa**: ¿Qué patrones de DDD aplicaste para resolver problemas de modelado en la fase 3?
- **erroresComunes**: ¿Qué errores comunes evitaste al aplicar TDD en la fase 2?
- **queDecisionesImplica**: ¿Qué decisiones de diseño tomaste en la fase 3 y por qué?

## Criterios de Evaluacion

- Documentación clara y concisa de comportamientos del sistema.
- Pruebas unitarias que cubren todas las funcionalidades del sistema.
- Código que refleja un modelo de dominio consistente y claro.
- Decisiones de diseño justificadas y documentadas.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
