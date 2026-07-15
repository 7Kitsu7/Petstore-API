# Automatización de Pruebas de API con Serenity BDD

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Serenity BDD](https://img.shields.io/badge/Serenity%20BDD-3.1.20-blue?style=for-the-badge)
![Cucumber](https://img.shields.io/badge/Cucumber-3.1.20-23D160?style=for-the-badge&logo=cucumber&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

Proyecto de automatización de pruebas API desarrollado para la plataforma pública **Swagger PetStore** (entidad `/pet`). La suite utiliza el patrón de diseño **Screenplay**, garantizando interacciones desacopladas de la lógica HTTP, alta reutilización de código y aserciones expresivas bajo un enfoque **BDD (Behavior-Driven Development)**.

---

# Informe de Resultados (Serenity BDD Report)

A continuación, se adjuntan las capturas del reporte automatizado generado tras la ejecución exitosa de los casos de prueba de la suite.

## Resumen General del Test (100% Exitoso)

![Resumen de Pruebas](./images/Resumen.png)

> **Métricas de efectividad que confirman que los 5 escenarios (incluyendo las filas del escenario parametrizado) se encuentran en estado Passing.**

---

## Cobertura Funcional por Características

![Vista de Características](./images/Cobertura.png)

> **Estadísticas de estabilidad y tiempos de ejecución globales que confirman un pipeline de pruebas sano y libre de fallos.**

---

## Detalle de Tags y Features Ejecutados

![Detalle de Cobertura](./images/Detalle.png)

> **Desglose de etiquetas aplicadas para segmentar la ejecución entre Happy Paths y Escenarios Negativos bajo el Feature de Gestión de Mascotas.**

---

# Flujos Automatizados (Feature Files)

- **Obtener Mascota por ID (`CP01_Pet`)**
  - Valida la persistencia del registro y consulta una mascota preexistente mediante una petición **GET**.

- **Crear Mascota (`CP02_Pet`)**
  - Creación parametrizada y dinámica de nuevas entidades enviando payloads mínimos obligatorios.

- **Actualizar Mascota (`CP03_Pet`)**
  - Modificación de los datos de una mascota utilizando el método **PUT**, reutilizando variables almacenadas en memoria.

- **Eliminar Mascota (`CP04_Pet`)**
  - Eliminación del registro mediante una petición **DELETE**.

- **Consulta de Mascota Inexistente (`CP05_Pet`)**
  - Escenario negativo que valida el manejo de errores de la API esperando un código **404 Not Found**.

---

# Arquitectura del Proyecto

Estructura modular basada en el patrón **Screenplay**.

```text
src/
├── main/
│   └── java/
│       └── org.example/
│           ├── Questions/
│           │   └── ResponseCode
│           └── Tasks/
│               ├── DeletePet
│               ├── GetPet
│               ├── PostPet
│               └── PutPet
└── test/
    ├── java/
    │   └── org.example/
    │       ├── StepDefinitions/
    │       │   ├── ParametersDefinitions
    │       │   └── PetstoreStepDefinition
    │       └── RunnerTest.java
    └── resources/
        └── features/
            └── petstore.feature
      
```

---

# Stack Tecnológico

> [!NOTE]
>
> -  **Lenguaje:** Java 17
> -  **Framework:** Serenity BDD v3.1.20
> -  **BDD:** Cucumber v3.1.20
> -  **Cliente HTTP:** REST Assured
> -  **Build Tool:** Maven
> -  **API bajo prueba:** https://petstore.swagger.io/v2

---

# Instalación y Ejecución Local

> [!IMPORTANT]
>
> **Requisitos Previos**
>
> - Java JDK 17 instalado.
> - Apache Maven instalado y configurado en las variables de entorno.

## Clonar el repositorio

```bash
git clone https://github.com/7Kitsu7/Petstore-API.git
cd Petstore-API
```

---

## Ejecutar la suite de pruebas

Compilar el proyecto, descargar dependencias y ejecutar todos los escenarios.

```bash
mvn clean verify
```

---

## Generar el reporte HTML manualmente

Si deseas regenerar manualmente el reporte interactivo de Serenity:

```bash
mvn serenity:aggregate
```

---

> [!TIP]
>
> Una vez finalizada la ejecución, abre el reporte desde:
>
> ```text
> target/site/serenity/index.html
> ```
