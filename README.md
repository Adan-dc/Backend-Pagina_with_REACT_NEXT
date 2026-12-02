# Proyecto Botillería J&C - Microservicios Spring Boot

Este repositorio contiene el backend de la botillería J&C, basado en arquitectura de microservicios desarrollados con **Java 21**, **Spring Boot 4.1.3**, **Maven** y **MySQL / MariaDB** (servidor de XAMPP).  
El sistema utiliza autenticación mediante **Auth0** con **JWT**, documentación con **Swagger / OpenAPI** y comunicación con el front (Next.js) mediante rutas REST. Cada microservicio se ejecuta por separado en su propio puerto y tiene su propia base de datos.

---

## Microservicios creados

| N° | Microservicio | Puerto | Descripción general |
|---:|---|---:|---|
| 1 | `backend_usuario` | 8080 | Gestión de usuarios y roles (Administrador, Vendedor, Cliente). Actúa como servidor de recursos que valida el JWT de Auth0. |
| 2 | `microservicio-categoria` | 8084 | Gestión de las categorías de productos. |
| 3 | `service-productos` | 8085 | Gestión de productos, ofertas, precio final e imágenes. |
| 4 | `microservicio-inventario` | 8086 | Gestión del stock de cada producto, stock crítico y descuento de stock por orden. |
| 5 | `service-ordenes` | 8087 | Gestión de órdenes de compra y su detalle, con los datos del cliente. |

---

## Bases de datos utilizadas

| Microservicio | Base de datos |
|---|---|
| `backend_usuario` | `botilleria_usuarios` |
| `microservicio-categoria` | `db_categorias` |
| `service-productos` | `db_productos` |
| `microservicio-inventario` | `db_inventario` |
| `service-ordenes` | `db_ordenes` |

---

## Bibliotecas utilizadas

### `backend_usuario`

- **Spring Data JPA:** persistencia de usuarios y roles en base de datos.
- **Spring Security OAuth2 Resource Server:** validación del token JWT emitido por Auth0 en las rutas protegidas.
- **Spring Validation:** validación de datos recibidos en las peticiones.
- **Spring Web MVC:** creación de controladores REST.
- **MySQL Connector/J:** conexión con base de datos MySQL.
- **Lombok:** reducción de código repetitivo como getters, setters y constructores.
- **Spring Boot Test:** pruebas unitarias y de integración.
- **Springdoc OpenAPI / Swagger:** documentación y prueba de endpoints REST.

### `microservicio-categoria`

- **Spring Data JPA:** persistencia de categorías.
- **Spring Web MVC:** exposición de endpoints REST.
- **Spring Boot DevTools:** reinicio automático durante el desarrollo.
- **MySQL Connector/J:** conexión con MySQL.
- **Lombok:** reducción de código repetitivo.
- **Spring Boot Test:** pruebas unitarias y de integración.

### `service-productos`

- **Spring Data JPA:** persistencia de productos e imágenes.
- **Spring Validation:** validación de datos de entrada.
- **Spring Web MVC:** exposición de endpoints REST, incluida la carga de imágenes (`multipart/form-data`).
- **MySQL Connector/J:** conexión con MySQL.
- **Lombok:** reducción de código repetitivo.
- **Spring Boot Test:** pruebas unitarias y de integración.
- **Springdoc OpenAPI / Swagger:** documentación de la API.

### `microservicio-inventario`

- **Spring Data JPA:** persistencia del stock y del registro de descuentos por orden.
- **Spring Web MVC:** exposición de endpoints REST.
- **Spring Boot DevTools:** reinicio automático durante el desarrollo.
- **MySQL Connector/J:** conexión con MySQL.
- **Lombok:** reducción de código repetitivo.
- **Spring Boot Test:** pruebas unitarias y de integración.

### `service-ordenes`

- **Spring Data JPA:** persistencia de órdenes y detalle de órdenes.
- **Spring Validation:** validación de datos de entrada.
- **Spring Web MVC:** exposición de endpoints REST.
- **MySQL Connector/J:** conexión con MySQL.
- **Lombok:** reducción de código repetitivo.
- **Spring Boot Test:** pruebas unitarias y de integración.
- **Springdoc OpenAPI / Swagger:** documentación de la API.

---

## Herramientas de instalación

Para ejecutar el proyecto se requiere tener instaladas las siguientes herramientas:

| Herramienta | Uso dentro del proyecto |
|---|---|
| **Java JDK 21** | Permite ejecutar los microservicios desarrollados con Spring Boot. |
| **Apache Maven** | Permite compilar el proyecto e instalar las dependencias declaradas en cada `pom.xml`. |
| **XAMPP (MariaDB / MySQL)** | Motor de base de datos utilizado por los microservicios. |
| **phpMyAdmin** | Herramienta visual para administrar las bases de datos. |
| **Node.js y npm** | Permiten ejecutar el front desarrollado con Next.js. |
| **Cuenta de Auth0** | Autenticación de usuarios y emisión de los tokens JWT. |
| **Postman** | Herramienta para probar las rutas REST del sistema. |
| **Git** | Control de versiones y subida del proyecto al repositorio remoto. |
| **Visual Studio Code** | Editor utilizado para desarrollar, ejecutar y modificar el código fuente. |

Para cargar las bases de datos ya armadas, importar el archivo de la rama `bases-de-datos`:

```bash
mysql -u root --max_allowed_packet=64M < botilleria.sql
```

---

## Ejemplos de rutas para ejecución de API REST

### Usuarios (`http://localhost:8080`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `http://localhost:8080/api/v1/usuarios` | Listar usuarios. |
| GET | `http://localhost:8080/api/v1/usuarios/rol/{rol}` | Listar usuarios según su rol. |
| POST | `http://localhost:8080/api/v1/usuarios/me/sincronizar` | Crear el usuario autenticado con rol Cliente si no existe, o devolver el existente. |
| POST | `http://localhost:8080/api/v1/usuarios/crear` | Crear un usuario. |
| PUT | `http://localhost:8080/api/v1/usuarios/{id}` | Actualizar un usuario existente. |
| DELETE | `http://localhost:8080/api/v1/usuarios/{id}` | Eliminar un usuario. |

Las rutas protegidas requieren la cabecera `Authorization: Bearer <token JWT de Auth0>`.

---

### Categorías (`http://localhost:8084`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `http://localhost:8084/api/categorias` | Listar categorías. |
| GET | `http://localhost:8084/api/categorias/{id}` | Buscar categoría por ID. |
| POST | `http://localhost:8084/api/categorias` | Crear una nueva categoría. |
| PATCH | `http://localhost:8084/api/categorias/{id}` | Actualizar una categoría existente. |

Ejemplo de envío de Categorías:

```json
{
  "nombre": "Cervezas",
  "descripcion": "Cervezas nacionales e importadas"
}
```

---

### Productos (`http://localhost:8085`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `http://localhost:8085/api/v1/productos` | Listar productos. |
| GET | `http://localhost:8085/api/v1/productos/{id}` | Buscar producto por ID. |
| GET | `http://localhost:8085/api/v1/productos/{id}/precio-final` | Obtener el precio final con la oferta aplicada. |
| POST | `http://localhost:8085/api/v1/productos` | Crear un nuevo producto. |
| PUT | `http://localhost:8085/api/v1/productos/{id}` | Actualizar un producto existente. |
| PUT | `http://localhost:8085/api/v1/productos/{id}/oferta` | Actualizar el porcentaje de oferta de un producto. |
| DELETE | `http://localhost:8085/api/v1/productos/{id}` | Eliminar un producto. |
| POST | `http://localhost:8085/api/v1/productos/{id}/imagen` | Subir la imagen de un producto (`multipart/form-data`). |
| GET | `http://localhost:8085/api/v1/productos/{id}/imagen` | Obtener la imagen de un producto. |

Ejemplo de envío de Productos:

```json
{
  "codigo": "CER-001",
  "nombre": "Cerveza Lager 470 ml",
  "descripcion": "Cerveza rubia tipo lager",
  "precio": 1500,
  "oferta": 10,
  "categoriaid": 1
}
```

---

### Inventario (`http://localhost:8086`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `http://localhost:8086/api/inventario` | Listar el inventario. |
| GET | `http://localhost:8086/api/inventario/{id}` | Buscar registro de inventario por ID. |
| GET | `http://localhost:8086/api/inventario/producto/{productoId}` | Buscar el inventario de un producto. |
| POST | `http://localhost:8086/api/inventario` | Crear el inventario de un producto. |
| PATCH | `http://localhost:8086/api/inventario/{id}` | Actualizar el stock de un registro. |
| GET | `http://localhost:8086/api/inventario/critico` | Listar los productos con stock crítico. |
| POST | `http://localhost:8086/api/inventario/producto/{productoId}/descontar` | Descontar stock de un producto. |
| POST | `http://localhost:8086/api/inventario/orden/descontar` | Descontar el stock de todos los productos de una orden. |

Ejemplo de envío de Inventario:

```json
{
  "productoId": 1,
  "stockDisponible": 20,
  "stockCritico": 5
}
```

Ejemplo de descuento de stock por orden:

```json
{
  "ordenId": 1,
  "productos": [
    { "productoId": 1, "cantidad": 2 },
    { "productoId": 3, "cantidad": 1 }
  ]
}
```

---

### Órdenes (`http://localhost:8087`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `http://localhost:8087/api/v1/ordenes` | Listar órdenes. |
| GET | `http://localhost:8087/api/v1/ordenes/{id}` | Buscar orden por ID. |
| GET | `http://localhost:8087/api/v1/ordenes/cliente/{clienteId}` | Listar las órdenes de un cliente. |
| POST | `http://localhost:8087/api/v1/ordenes` | Crear una nueva orden. |
| PUT | `http://localhost:8087/api/v1/ordenes/{id}` | Actualizar una orden existente. |
| DELETE | `http://localhost:8087/api/v1/ordenes/{id}` | Eliminar una orden. |

Ejemplo de envío de Órdenes:

```json
{
  "clienteId": 1,
  "nombreCliente": "Gabriel",
  "apellidosCliente": "Gonzalez",
  "correoCliente": "gabriel@correo.cl",
  "fecha": "2026-12-02",
  "total": 3000,
  "codigo": "ORD-0001",
  "calle": "Av. Principal 123",
  "departamento": "",
  "region": "Metropolitana",
  "comuna": "Santiago",
  "indicaciones": "Tocar el timbre",
  "productos": [
    {
      "productoId": 1,
      "nombreProducto": "Cerveza Lager 470 ml",
      "cantidad": 2,
      "precio": 1500
    }
  ]
}
```

---

## Ejemplos de rutas para ejecución de Swagger

| Servicio | Ruta Swagger |
|---|---|
| Usuarios | `http://localhost:8080/swagger-ui.html` |
| Productos | `http://localhost:8085/swagger-ui.html` |
| Órdenes | `http://localhost:8087/swagger-ui.html` |

Los microservicios de Categorías (8084) e Inventario (8086) no tienen Swagger configurado, por lo que sus rutas se prueban con Postman.
