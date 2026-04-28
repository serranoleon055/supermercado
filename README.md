# Supermercado API

REST API desarrollada con Spring Boot para la gestión de un supermercado.

## Tecnologías

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok

## Entidades

- **Producto**: CRUD completo
- **Sucursal**: CRUD completo
- **Venta**: CRUD con detalle de venta y cálculo de total automático

## Endpoints principales

| Método | Ruta                | Descripción               |
| ------ | ------------------- | ------------------------- |
| GET    | /api/productos      | Listar productos          |
| POST   | /api/productos      | Crear producto            |
| PUT    | /api/productos/{id} | Modificar producto        |
| DELETE | /api/productos/{id} | Eliminar producto         |
| GET    | /api/ventas         | Listar ventas con detalle |
| POST   | /api/ventas         | Crear venta               |

## Cómo ejecutar

1. Clonar el repositorio
2. Crear base de datos MySQL: `CREATE DATABASE supermercado_db;`
3. Copiar `application.properties.example` a `application.properties` y completar los datos
4. Ejecutar con `./mvnw spring-boot:run`
