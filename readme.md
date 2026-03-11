# Memoria Técnica: Aplicación de Información Turística (Málaga)

## 1. Introducción
Este proyecto consiste en el desarrollo de una aplicación web para la gestión y consulta de información sobre distritos de Málaga. Se ha desarrollado utilizando **Spring Boot MVC**, integrando seguridad y persistencia de datos en la nube.

## 2. Arquitectura de la Aplicación
La aplicación sigue un patrón de capas bien definido:

* **config**: Configuración de seguridad (`SecurityConfig`) y forzado de conexión a MongoDB Atlas (`MongoConfigForced`).
* **domain**: Entidades de datos (POJOs) que mapean con la colección de MongoDB.
* **repository**: Interfaz `DistritoRepository` que extiende de `MongoRepository` para operaciones CRUD y consultas derivadas.
* **service**: Capa de lógica de negocio (`DistritoService`) que intermedia entre el controlador y el repositorio.
* **web**:
    * **dto**: Objetos de transferencia de datos (`DistritoForm`) para validación de entradas.
    * **publics**: Controlador para acceso público (lectura, búsquedas y estadísticas).
    * **admin**: Controlador protegido para operaciones de escritura (Alta, Baja, Modificación).
    * **exception**: Manejo global de errores mediante `GlobalExceptionHandler`.

## 3. Flujo Lógico y Ciclo de Vida (MVC)
Esta sección describe el funcionamiento interno del framework desde el arranque hasta la entrega de la interfaz al usuario.

### 3.1. Proceso de Arranque (Startup)
Al iniciar la aplicación mediante la clase `@SpringBootApplication`, ocurren tres hitos fundamentales:
1.  **Creación del ApplicationContext**: Spring inicializa el contenedor de Beans.
2.  **Component Scan**: Se localizan automáticamente todas las clases anotadas con `@Controller`, `@Service` y `@Repository` para su gestión.
3.  **Auto-configuración (Spring Boot Magic)**: Basándose en las dependencias del proyecto, se levanta automáticamente un servidor **Tomcat embebido (8080)**, se configura el **DispatcherServlet** (Front Controller) y se inicializa el **ThymeleafViewResolver**.



### 3.2. Ciclo de una Petición HTTP
Cuando un usuario solicita una ruta (ej. `GET /`), se sigue este recorrido lógico:

1.  **Security Filter Chain**: Spring Security intercepta la petición para validar permisos.
2.  **DispatcherServlet**: Actúa como punto de entrada único, buscando el controlador y método que coincida con la URL solicitada.
3.  **Controller & Model**: El controlador ejecuta la lógica necesaria (invocando al Servicio) y añade los datos resultantes al objeto `Model`. Finalmente, devuelve el **nombre lógico** de la vista (ej: `"index"`).
4.  **Procesamiento de Plantilla (Thymeleaf)**: El motor de plantillas localiza el archivo en `src/main/resources/templates/index.html` y "renderiza" el contenido.
    * Sustituye etiquetas dinámicas (`th:text`, `th:each`).
    * Inserta fragmentos reutilizables (navbar, footer).
    * Evalúa lógica condicional (`th:if`).
5.  **Respuesta HTTP**: El servidor envía al navegador un documento **HTML estático final**, fruto del renderizado previo en servidor.



## 4. Tecnologías Utilizadas
* **Backend**: Java, Spring Boot (Web, Security, Data MongoDB).
* **Base de Datos**: MongoDB Atlas (NoSQL).
* **Frontend**: Thymeleaf, HTML5, CSS3.