Backend en **Spring Boot** para gestionar el recurso **Marcas de productos** del Sistema de Gestión Comercial y Facturación (SGCF), con arquitectura por capas, API REST, vista administrativa con Thymeleaf, filtro e interceptor.

Los datos se guardan **en memoria** (`HashMap` dentro de la capa de servicio). No se usan repositorios, Spring Data JPA ni base de datos.

## Requisitos
- Java 17 o superior
- Maven 3.8+ (o el Maven integrado de IntelliJ IDEA / Eclipse / VS Code)
- Postman (para importar la colección)

## Dependencias (pom.xml)
- spring-boot-starter-web
- spring-boot-starter-thymeleaf
- spring-boot-starter-validation
- spring-boot-starter-test (solo pruebas)

## Instalación y ejecución
```bash
git clone https://github.com/aramost-collab/U2-SGCF-Ramos-Alex.git
cd U2-SGCF-Ramos-Alex
mvn spring-boot:run
```
La aplicación inicia en `http://localhost:8080`.

También se puede abrir el proyecto en el IDE y ejecutar `SgcfApplication.java`.

## Estructura
```
src/main/java/com/uteq/sgcf/
├── SgcfApplication.java
├── model/        Marca.java
├── dto/          MarcaRequest.java, MarcaResponse.java
├── service/      MarcaService.java, MarcaServiceImpl.java
├── controller/   MarcaRestController.java, MarcaWebController.java
├── config/       AuditoriaFilter.java, TiempoInterceptor.java, WebConfig.java
└── exception/    GlobalExceptionHandler.java (+ excepciones y ApiError)
src/main/resources/
├── application.properties
└── templates/marcas.html
postman/U2_SGCF_Ramos_Alex.postman_collection.json
```

## Atributos de Marca
`id`, `nombre`, `paisOrigen`, `descripcion`, `fechaRegistro`, `activa`, `sitioWeb`, `categoria`.

## Reglas de negocio
1. No se permiten marcas con nombre duplicado (sin distinguir mayúsculas) → HTTP 409.
2. No se puede eliminar una marca **activa**; primero hay que desactivarla → HTTP 409.
3. Validaciones de entrada (nombre, país y categoría obligatorios, URL válida, fecha no futura) → HTTP 400.

## Endpoints
| Método | Endpoint | Funcionalidad | Códigos |
|---|---|---|---|
| GET | `/api/marcas` | Consultar todas | 200 |
| GET | `/api/marcas/{id}` | Consultar una | 200, 404 |
| POST | `/api/marcas` | Registrar | 201, 400, 409 |
| PUT | `/api/marcas/{id}` | Actualizar | 200, 400, 404, 409 |
| DELETE | `/api/marcas/{id}` | Eliminar | 204, 404, 409 |
| GET | `/marcas` | Vista Thymeleaf (HTML) | 200 |

Ejemplo de cuerpo para POST/PUT:
```json
{
  "nombre": "Nike",
  "paisOrigen": "Estados Unidos",
  "descripcion": "Ropa y calzado deportivo",
  "categoria": "Deportes",
  "sitioWeb": "https://www.nike.com",
  "fechaRegistro": "2024-05-10",
  "activa": true
}
```
Al iniciar, la aplicación carga dos marcas de ejemplo: Samsung (id 1, activa) y Sony (id 2, inactiva).

## Pruebas con Postman
1. Importar `postman/U2_SGCF_Ramos_Alex.postman_collection.json`.
2. Con la aplicación en ejecución, correr la colección completa (Runner) **en orden** y **una sola vez por arranque**, porque los datos están en memoria.
3. La colección contiene 13 solicitudes (operaciones correctas y casos de error) con verificación de códigos de estado.

## Filtro e interceptor
- `AuditoriaFilter` (filtro de Servlet): imprime en consola el método HTTP y la URL de cada solicitud.
- `TiempoInterceptor` (interceptor de Spring MVC): imprime el tiempo de procesamiento y el código HTTP de respuesta.
