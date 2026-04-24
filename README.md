# API REST de Gestión de Libros

Este proyecto es una API REST desarrollada con **Java** y **Spring Boot** para la gestión de un catálogo de libros. Permite realizar operaciones CRUD completas, incluyendo validaciones de datos y un manejo global de excepciones.

## 🚀 Tecnologías Utilizadas

* **Java 17+**
* **Spring Boot 3.x**
* **Spring Data JPA**: Para la persistencia de datos.
* **Jakarta Validation**: Para asegurar la integridad de los campos.
* **Maven**: Gestor de dependencias.

## 📂 Estructura del Proyecto

El proyecto sigue una arquitectura de capas bien definida dentro del paquete `mx.unam.aragon.ico.te.apiLibro`:

* **`controlador`**: Contiene `LibroController`, que define los puntos de acceso de la API.
* **`modelo`**: Contiene la entidad `Libro` con sus respectivas anotaciones de JPA y validaciones.
* **`service`**: Contiene la lógica de negocio en `LibroService`.
* **`repo`**: Interfaz `LibroRepo` que extiende de `JpaRepository`.
* **`exception`**: Manejo centralizado de errores mediante `Excepciones` y `@RestControllerAdvice`.

## 🛠️ Endpoints Principales

La URL base para todos los endpoints es: `/api/libros`

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| **GET** | `/api/libros` | Obtiene la lista de todos los libros. |
| **GET** | `/api/libros/{id}` | Busca un libro por su ID único. |
| **POST** | `/api/libros` | Crea un nuevo libro (Requiere validación). |
| **PUT** | `/api/libros/{id}` | Actualización total de un registro. |
| **PATCH** | `/api/libros/{id}` | Actualización parcial (ej. solo el precio). |
| **DELETE** | `/api/libros/{id}` | Elimina un libro del sistema. |

## 🧪 Ejemplo de Objeto JSON (Libro)

```json
{
  "titulo": "El Psicoanalista",
  "autor": "John Katzenbach",
  "editorial": "Ediciones B",
  "correoEditorial": "contacto@edicionesb.com",
  "precio": 350.00,
  "genero": "Thriller"
}
