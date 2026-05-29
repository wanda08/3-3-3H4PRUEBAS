# API REST CRUD - Productos

## Descripción

Este proyecto consiste en una API REST desarrollada con Spring Boot que permite realizar operaciones CRUD (Crear, Leer, Actualizar y Eliminar) sobre una entidad llamada Producto.

La aplicación utiliza Spring Data JPA para la persistencia de datos y H2 Database como base de datos en memoria. Las pruebas de funcionamiento se realizaron utilizando Postman y la consola H2.

---

# Características

* API REST funcional
* Operaciones CRUD completas
* Uso de Spring Boot
* Persistencia de datos con Spring Data JPA
* Base de datos H2 en memoria
* Arquitectura organizada en capas
* Endpoints HTTP para gestión de productos
* Integración con Postman para pruebas
* Consola H2 para visualizar datos almacenados

---

# Tecnologías utilizadas

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Maven
* Postman

---

# Estructura del proyecto

```plaintext id="8c79x5"
src
│
├── controller
│   └── ProductoController.java
│
├── model
│   └── Producto.java
│
├── repository
│   └── ProductoRepository.java
│
└── resources
    └── application.properties
```

---

# Funcionamiento de la API

La API funciona mediante peticiones HTTP enviadas a diferentes endpoints. Cada endpoint realiza una operación específica sobre la entidad Producto.

La información se almacena temporalmente en una base de datos H2 en memoria mientras la aplicación está en ejecución.

---

# Endpoints disponibles

## Obtener todos los productos

```http id="e5mx80"
GET /api/productos
```

---

## Obtener producto por ID

```http id="9r9n9h"
GET /api/productos/{id}
```

---

## Crear producto

```http id="wd33i4"
POST /api/productos
```

### Body JSON

```json id="kv4d0u"
{
  "nombre": "Libreta",
  "precio": 4.5
}
```

---

## Actualizar producto

```http id="evg2rt"
PUT /api/productos/{id}
```

### Body JSON

```json id="d65t8t"
{
  "nombre": "Libreta A5",
  "precio": 5.0
}
```

---

## Eliminar producto

```http id="j6bcyg"
DELETE /api/productos/{id}
```

---

# Configuración de la base de datos H2

Archivo:

```plaintext id="zh8r2j"
src/main/resources/application.properties
```

Configuración:

```properties id="ehqzw0"
spring.h2.console.enabled=true
spring.datasource.url=jdbc:h2:mem:productosdb
spring.jpa.hibernate.ddl-auto=update
logging.level.org.hibernate.SQL=DEBUG
```

---

# Ejecución del proyecto

## Windows

```powershell id="ycjsdc"
.\mvnw.cmd spring-boot:run
```

---

## Linux / Mac

```bash id="c7h1h0"
./mvnw spring-boot:run
```

---

# Acceso a H2 Console

URL:

```plaintext id="ap0s0l"
http://localhost:8080/h2-console
```

Configuración:

```plaintext id="z4e6cg"
JDBC URL: jdbc:h2:mem:productosdb
User: sa
Password: vacío
```

---

# Pruebas realizadas

Las pruebas CRUD fueron realizadas utilizando Postman y la terminal PowerShell.

Se verificó correctamente:

* Creación de productos
* Consulta de registros
* Actualización de información
* Eliminación de productos
* Persistencia en H2 Database

---

# Autor
Wendolyn Moran 24200174
