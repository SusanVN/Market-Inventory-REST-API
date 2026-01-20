# Market Inventory REST API

API REST desarrollada en **Java con Spring Boot** para la gestión de inventario de un sistema tipo market.  
Permite administrar productos y proveedores, así como realizar consultas y reportes de productos por proveedor, devolviendo respuestas en formato **JSON**.

El proyecto está diseñado siguiendo **arquitectura hexagonal**, separando claramente las capas de infrastructure, application y domain.

---

## Arquitectura

El proyecto implementa **Arquitectura Hexagonal (Ports & Adapters)** y se organiza en tres capas principales:

- **Infrastructure**
    - Controllers (REST Controllers)
    - Database (Entidades JPA y Repositorios)
- **Application**
    - Casos de uso (Use Cases)
    - DTOs de Request y Response
- **Domain**
    - Servicios de negocio
    - Interfaces del dominio

Esta arquitectura permite un bajo acoplamiento y facilita la escalabilidad y mantenibilidad del sistema.

---


## Estructura del proyecto

```text
src
└── main
    ├── java
    │   └── com.cibertec.marketinventory
    │       ├── infrastructure
    │       │   ├── controllers
    │       │   └── databases
    │       │       ├── dto
    │       │       └── repositories
    │       ├── application
    │       │   └── usecases
    │       │       ├── dto
    │       │       ├── implementation
    │       │       └── interfaces
    │       └── domain
    │           ├── implementation
    │           └── interfaces
    └── resources
        ├── application.yml
        └── scripts
            └── BD2_Vilchez.sql

```
## Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Web (REST API)
- Spring Data JPA
- Spring Validation
- Lombok
- MySQL
- Maven
- Postman

---

## Base de datos

### Nombre de la base de datos
```sql
BD2_Vilchez
```
### Tabla `proveedores`

- `id`
- `nombre_proveedor`
- `direccion`
- `apoderado_legal`

### Tabla `productos`

- `id`
- `nombre_producto`
- `cantidad`
- `precio_unitario`
- `proveedor_id` (FK)

### Relación

- Un **proveedor** puede tener **múltiples productos** (Many-to-One).

El script SQL de creación de la base de datos e inserción de registros de prueba se encuentra incluido dentro del proyecto.

---

## Configuración de la base de datos

El proyecto utiliza configuración mediante `application.yml`:

```yaml
spring:
  application:
    name: MarketInventory_API
  datasource:
    url: jdbc:mysql://localhost:3306/BD2_Vilchez
    username: ${username}
    password: ${password}
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    show-sql: true
    hibernate:
      ddl-auto: update
```
---

## Ejecución del proyecto
1️⃣ Clonar el repositorio
```
git clone https://github.com/SusanVN/Market-Inventory-REST-API.git
```
2️⃣ Acceder al proyecto
```
cd MarketInventory-API
```
3️⃣ Ejecutar la aplicación
```
mvn spring-boot:run
```
---
## Endpoints disponibles
### Productos

- Listar productos: GET /producto/list

- Agregar producto: POST /producto/save

- Eliminar producto: DELETE /producto/delete/{id}

### Proveedores

- Listar proveedores: GET /proveedor/list

### Reportes
Listar productos por proveedor

- GET /reporte/productos-por-proveedor/{id}


Este endpoint retorna:

- Nombre del producto
- Cantidad
- Precio unitario
- Nombre del proveedor
- Dirección
- Apoderado legal
---
## Pruebas

Los servicios REST fueron probados utilizando Postman, validando:

- Respuestas en formato JSON

- Códigos HTTP correctos (200, 201, 204)

- Manejo de errores cuando los recursos no existen

---
## Funcionalidades implementadas

- Gestión de productos

- Gestión de proveedores

- Consulta de productos por proveedor

- Validaciones de datos de entrada

- Arquitectura hexagonal

- Respuestas RESTful

## Aprendizajes y competencias desarrolladas

- Desarrollo de APIs REST con Spring Boot
- Implementación de arquitectura hexagonal
- Persistencia con JPA e Hibernate
- Modelado de entidades y relaciones
- Uso de DTOs y validaciones
- Uso correcto de códigos HTTP
- Pruebas de servicios REST con Postman