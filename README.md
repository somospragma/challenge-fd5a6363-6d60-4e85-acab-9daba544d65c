# Aplicación de BDD, TDD y DDD en un microservicio

El equipo de desarrollo de una empresa fintech está trabajando en un nuevo microservicio para gestionar transacciones financieras. El objetivo es aplicar técnicas de BDD (Behavior Driven Development), TDD (Test Driven Development) y DDD (Domain Driven Design) para garantizar un desarrollo robusto y alineado con las necesidades del negocio. El sistema debe ser capaz de registrar transacciones, validar su integridad y asegurar la consistencia de los datos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Técnicas de desarrollo BDD, TDD y DDD |
| **Nivel** | advanced-l2 |
| **Tipo** | mixed |
| **Tiempo estimado** | 4-6 horas |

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

### Fase 1: Definición de Requisitos y Especificaciones

**Objetivo:** Identificar y documentar los requisitos funcionales y no funcionales del microservicio, utilizando lenguaje de negocio.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Investiga y documenta los requisitos del negocio para el microservicio de transacciones financieras.
- Define las especificaciones de comportamiento utilizando lenguaje de negocio.

**Entregable:** Documento con los requisitos y especificaciones de comportamiento en lenguaje de negocio.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo describirías las funcionalidades a un usuario no técnico.
- Considera las restricciones y reglas de negocio que deben ser cumplidas.

</details>

### Fase 2: Implementación de TDD

**Objetivo:** Desarrollar el microservicio utilizando TDD para garantizar la correcta implementación de las funcionalidades.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Escribe pruebas unitarias antes de implementar la funcionalidad.
- Desarrolla el código necesario para pasar las pruebas.

**Entregable:** Código del microservicio con pruebas unitarias que pasan.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que las pruebas deben ser pequeñas y enfocadas en una funcionalidad específica.
- Utiliza el ciclo rojo-verde-refactor para desarrollar el código.

</details>

### Fase 3: Aplicación de DDD

**Objetivo:** Aplicar DDD para modelar el dominio y asegurar que el microservicio esté alineado con las necesidades del negocio.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identifica los agregados y entidades del dominio.
- Modela las relaciones y transiciones entre los agregados y entidades.

**Entregable:** Modelo del dominio y diagrama de relaciones entre agregados y entidades.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo los diferentes elementos del dominio interactúan entre sí.
- Considera las transiciones y estados de los agregados y entidades.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un agregado en el contexto de DDD y cómo se aplica en este microservicio?
- **paraQueSirve**: ¿Para qué sirve escribir pruebas unitarias antes de implementar la funcionalidad en TDD?
- **comoSeUsa**: ¿Cómo se usa el ciclo rojo-verde-refactor en TDD para desarrollar el microservicio?
- **erroresComunes**: ¿Cuáles son los errores comunes al aplicar DDD y cómo los evitarías en este proyecto?
- **queDecisionesImplica**: ¿Qué decisiones implica modelar el dominio utilizando DDD y cómo afectan al microservicio?

## Criterios de Evaluacion

- Documentar los requisitos y especificaciones de comportamiento en lenguaje de negocio.
- Escribir pruebas unitarias antes de implementar la funcionalidad.
- Desarrollar el código necesario para pasar las pruebas unitarias.
- Identificar y modelar los agregados y entidades del dominio.
- Crear un diagrama de relaciones entre agregados y entidades.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
