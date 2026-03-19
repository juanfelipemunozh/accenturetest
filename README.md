# API de Gestión de Franquicias (Franchise Management API)

Esta es una API REST desarrollada con **Spring Boot** para la gestión de franquicias, sus sucursales y los productos que cada una ofrece. El proyecto está construido siguiendo los principios de **Clean Architecture** (Arquitectura Hexagonal).

## Arquitectura

El proyecto está organizado en las siguientes capas:
- **Dominio:** Contiene los modelos de negocio y las interfaces de los puertos.
- **Aplicación:** Implementa los casos de uso (servicios).
- **Infraestructura:** Adaptadores de persistencia (MySQL con JPA), mappers y configuración técnica.
- **Interfaz (Controller):** Controladores REST que exponen los endpoints de la API.

## Requisitos Previos

- **Java 21:** Indispensable para ejecutar la aplicación.
- **Maven 3.8+:** Opcional (se puede usar el Maven Wrapper `./mvnw` incluido).
- **Docker y Docker Compose:** (Recomendado) Para un despliegue rápido.
- **MySQL 8+:** Si decides ejecutar la base de datos de manera local fuera de Docker.

## Despliegue Local

### Opción 1: Usando Docker Compose (Recomendado)

Esta opción despliega tanto la base de datos MySQL como la aplicación API en contenedores aislados.

1.  Asegúrate de tener Docker corriendo.
2.  Desde la raíz del proyecto (`accenturetest`), ejecuta:
    ```bash
    docker-compose up --build
    ```
3.  La API estará disponible en `http://localhost:8080`.

### Opción 2: Sin Docker (Manual)

1.  **Configurar Base de Datos:**
    - Ten una instancia de MySQL corriendo.
    - Crea una base de datos llamada `franchise_db`.
    - Actualiza las credenciales en `src/main/resources/application.properties`:
      ```properties
      spring.datasource.url=jdbc:mysql://localhost:3306/franchise_db
      spring.datasource.username=TU_USUARIO
      spring.datasource.password=TU_PASSWORD
      ```

2.  **Construir y Ejecutar:**
    - En la raíz del proyecto, ejecuta:
      ```bash
      ./mvnw spring-boot:run
      ```
    - O si prefieres generar el jar:
      ```bash
      ./mvnw clean package
      java -jar target/accenturetest-0.0.1-SNAPSHOT.jar
      ```

## Endpoints Principales

-   **Franquicias:** `POST /api/franchises`, `PUT /api/franchises/{id}/name`
-   **Sucursales:** `POST /api/franchises/{franchiseId}/branches`, `PUT /api/branches/{id}/name`
-   **Productos:** `POST /api/branches/{branchId}/products`, `DELETE /api/branches/{branchId}/products/{id}`, `PUT /api/products/{id}/stock`, `PUT /api/products/{id}/name`
-   **Consulta Especial:** `GET /api/franchises/{id}/top-products` (Encuentra el producto con más stock por sucursal dentro de una franquicia).

## Tecnologías Utilizadas

-   **Backend:** Java 21, Spring Boot 3.x, Spring Data JPA.
-   **Base de Datos:** MySQL.
-   **Utilidades:** Lombok.
-   **Arquitectura:** Clean Architecture.
