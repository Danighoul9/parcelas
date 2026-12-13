# Práctica Parcela
Práctica trabajo en pareja con Git sobre parcelas
## Autores
- Personas: 
  - Daniel Díaz Campoy 
  - Mirian Gonzalez Rodríguez
# Gestión de Parcelas, Sensores y Producciones

Aplicación web desarrollada con Spring Boot para gestionar parcelas agrícolas, sensores y producciones.

La aplicación permite:

- Consultar, crear, editar y eliminar parcelas, y filtrarlas por nombre y tipo de cultivo.
- Consultar, crear, editar y eliminar sensores, y filtrarlos por nombre y tipo.
- Registrar y consultar producciones, filtrarlas por producto y calidad, y ver sus datos de detalle.
- Asociar sensores y producciones a parcelas y consultar esas relaciones desde sus páginas de detalle.
- Consultar lecturas de sensores con filtros por sensor y fechas, ordenación y paginación.
- Consultar un panel con el resumen de parcelas y producciones, incluido el historial de las cinco producciones más recientes.
- Validar los datos introducidos en los formularios y confirmar las operaciones de borrado.

## Autores

- Daniel Díaz Campoy
- Mirian González Rodríguez

## Tecnologías

- Java 25
- Spring Boot
- Spring Data JPA
- Thymeleaf
- MariaDB
- Gradle
- Bootstrap

## Requisitos

Es necesario tener instalado:

- Java 25
- MariaDB

La conexión con tu base de datos se configura en `src/main/resources/application.yaml`.

Configuración actual:

```yaml
spring:
  datasource:
    url: jdbc:mariadb://localhost:3306/ejemplo //Dependiendo del puerto de tu DB
    username: usuario
    password: usuario
```

Si el usuario o la contraseña de MariaDB son diferentes, hay que modificarlos en `application.yaml`.
## Datos iniciales

El archivo `src/main/resources/data.sql` contiene varias parcelas de ejemplo.

Para cargarlas automáticamente al iniciar la aplicación, hay que añadir en `application.yaml`:

```yaml
sql:
  init:
    mode: always
```

Si no se quiere utilizar `data.sql`, las parcelas se pueden añadir manualmente desde IntelliJ o desde el formulario de la aplicación.

## Ejecución

Ejecutar la clase `ParcelasApplication` desde IntelliJ o utilizar Gradle:


Después, abrir en el navegador:  
`http://localhost:8080/`

## Endpoints

Los filtros reciben parámetros de consulta opcionales. Si no se indican, se muestran todos los registros.

| Método | Ruta | Función |
| :--- | :--- | :--- |
| `GET` | `/` | Muestra el panel con el resumen y las últimas producciones |

### Parcelas

| Método | Ruta | Función |
| :--- | :--- | :--- |
| `GET` | `/parcelas?q={texto}&tipo={tipo}` | Lista y filtra parcelas por nombre y tipo de cultivo |
| `GET` | `/parcelas/nueva` | Abre el formulario para crear una parcela |
| `POST` | `/parcelas` | Crea o actualiza una parcela |
| `GET` | `/parcelas/{id}` | Muestra el detalle de una parcela |
| `GET` | `/parcelas/{id}/editar` | Abre el formulario para editar una parcela |
| `POST` | `/parcelas/eliminar/{id}` | Elimina una parcela |

### Sensores

| Método | Ruta | Función |
| :--- | :--- | :--- |
| `GET` | `/sensors?q={texto}&tipo={tipo}&parcelaId={id}` | Lista y filtra sensores por texto, tipo y parcela (parámetros opcionales) |
| `GET` | `/sensors/new` o `/sensors/new?parcela={id}` | Abre el formulario para crear un sensor; la parcela es opcional en la URL y, si se indica, queda preseleccionada. Sin ese parámetro, se puede elegir en el formulario |
| `POST` | `/sensors` | Crea o actualiza un sensor |
| `GET` | `/sensors/{id}` | Muestra el detalle de un sensor |
| `GET` | `/sensors/update/{id}` | Abre el formulario para editar un sensor |
| `POST` | `/sensors/delete/{id}` | Elimina un sensor |
| `GET` | `/sensors/lecturas` | Muestra las lecturas de todos los sensores o de uno concreto |
| `GET` | `/sensors/lecturas?id={sensorId}&start={fecha-hora}&end={fecha-hora}` | Filtra las lecturas de un sensor por intervalo de fechas |

### Producciones

| Método | Ruta | Función |
| :--- | :--- | :--- |
| `GET` | `/producciones?producto={producto}&calidad={calidad}&parcelaId={id}` | Lista y filtra producciones por producto, calidad y parcela (parámetros opcionales) |
| `GET` | `/producciones/nueva?parcela={id}` | Abre el formulario para registrar una producción; puede preseleccionar una parcela |
| `POST` | `/producciones` | Crea o actualiza una producción |
| `GET` | `/producciones/{id}` | Muestra el detalle de una producción |
| `GET` | `/producciones/{id}/editar` | Abre el formulario para editar una producción |
| `POST` | `/producciones/eliminar/{id}` | Elimina una producción |

Las lecturas se paginan con los parámetros habituales `page` y `size`; por defecto se muestran 20 por página, ordenadas por fecha y hora descendente. Para filtrar por fechas hay que indicar `id`, `start` y `end`; las fechas usan el formato `yyyy-MM-dd'T'HH:mm:ss`.

Ejemplos: `/parcelas?q=olivar&tipo=OLIVAR`, `/sensors?tipo=HUMEDAD&parcelaId=1`, `/producciones?producto=ACEITUNA&calidad=EXTRA&parcelaId=1` y `/sensors/lecturas?id=1&start=2026-10-01T00:00:00&end=2026-10-02T00:00:00`. Los valores de tipo, producto y calidad dependen de las opciones de cada formulario.

## Trabajo realizado

El proyecto se desarrolló en pareja utilizando GitHub y haciendo PR (pull request por cada commit and push que haciamos hacia el develop)

### Daniel Díaz Campoy
#### Parte 1
- **Modelos y Datos:**
  - Creación del enumerado `TipoCultivo` con etiquetas.
  - Definición de la entidad JPA `Parcela` con sus anotaciones.
  - Creación del script de datos iniciales `data.sql`.
  - Creación de la interfaz `ParcelaRepository`.
- **Controlador y Vistas:**
  - Métodos `GET` en `ParcelaController` para el listado (`/parcelas`) y el detalle (`/parcelas/{id}`).
  - Plantillas Thymeleaf `lista.html` y `detalle.html`.
- **Extras de ampliación 1 y 3:**
  - Cálculo de la superficie total (`calcularSuperficieTotal()` en servicio, controlador y vista).
  - Consulta y ordenación alfabética por nombre (`findAllByOrderByNombreAsc()`).

#### Parte 2
- **Preparación y diseño de la aplicación:**
  - Preparacion del proyecto trayendo sensores de la otra practica, añadiendo un nuevo layout y css y un nuevo fragmento comunes.html
  - Implementación del modo claro como ampliación.
- **Parcelas y sensores:**
  - Actualización de los filtros para buscar por texto y tipo mediante parámetros `RequestParam`.
  - Incorporación de un modal de confirmación antes de borrar registros.
- **Producciones y panel:**
  - Validación de los datos de producción y creación de sus vistas para listar, consultar, crear y editar.
  - Presentación de las cinco producciones más recientes en el panel usando Bootstrap.
- **Mensajes:**
  - Creación de los archivos `messages.properties` para los textos de la aplicación.

#### Parte 3
- **Relaciones y consultas:**
  - Incorporación de las relaciones entre parcelas, sensores, producciones y lecturas para consultar los elementos asociados a cada parcela.
  - Añadido el filtrado de producciones por parcela, además de los filtros de producto y calidad.
- **Lecturas y rendimiento:**
  - Añadidas consultas paginables para listar lecturas y filtrarlas por sensor y fechas, integradas con el servicio y el controlador de sensores.
  - Aplicación de transacciones en operaciones de guardado y borrado; el borrado de una parcela comprueba que no tenga sensores o producciones asociados.
- **Validaciones y formularios:**
  - Control de códigos de sensor duplicados y ajuste de los formularios numéricos para admitir hasta dos decimales.

### Mirian González Rodríguez
#### Parte 1
- **Servicio:**
  - Definición de la interfaz `ParcelaService`.
  - Implementación en `ParcelaServiceImpl` (incluyendo gestión de excepciones 404).
- **Formulario y Borrado:**
  - Métodos `GET` y `POST` para la creación de parcelas (`/parcelas/nueva` y `/parcelas`).
  - Método `POST` para la eliminación de parcelas (`/parcelas/eliminar/{id}`).
  - Plantilla Thymeleaf `formulario.html` con desplegable de cultivos y botón de eliminación.
- **Extras de ampliación 2 y 4:**
  - Filtrado de parcelas por tipo de cultivo (`findByTipoCultivo()`, ruta `@GetMapping("/cultivo/{tipo}")` y botones de filtro).
  - Edición de parcelas existentes (`@GetMapping("/{id}/editar")` y campo oculto `id` en el formulario).

#### Parte 2
- **Sensores y parcelas:**
  - Incorporación de validaciones en las entidades de parcela y sensor.
- **Producciones:**
  - Creación de la entidad `Produccion` y de su filtrado por producto y calidad mediante parámetros `RequestParam`.
  - Implementación del recuento de producciones por calidad y de la consulta de las cinco producciones más recientes.
- **Panel de inicio:**
  - Implementación de `InicioController` y de los datos mostrados en `dashboard.html`.
  - Incorporación del recuento de parcelas y de las estadísticas de producción en el panel.
- **Mensajes:**
  - Creación de los archivos `messages.properties` en colaboración con Daniel.

#### Parte 3
- **Lecturas de sensores:**
  - Creación de la entidad `Lectura`, su repositorio y las consultas necesarias para consultar y eliminar las lecturas asociadas a un sensor.
  - Generación inicial de 1.000 lecturas de ejemplo, repartidas entre los sensores, y creación de la vista paginada de lecturas con un fragmento reutilizable de paginación.
- **Relaciones y vistas:**
  - Asociación de sensores y producciones a parcelas y visualización de estos elementos en el detalle de cada parcela.
  - Incorporación de enlaces entre parcelas, sensores y producciones, y mejoras en el detalle de sensores para mostrar el número y la última lectura.
- **Filtros y rendimiento:**
  - Añadido el filtrado de sensores por parcela, además de por texto y tipo.
  - Uso de `EntityGraph` en las consultas de listados para cargar las relaciones necesarias y evitar consultas N+1.

### PREGUNTAS

### ¿Qué método hemos elegido para generar las lecturas?

Las generamos al iniciar la aplicación mediante `GeneradorLecturas`, que implementa `CommandLineRunner`.
Si ya hay lecturas guardadas, no se generan más. Si no las hay, se crean 1.000 y se reparten entre los sensores; con los cinco sensores iniciales,
corresponden 200 a cada uno, con una hora de diferencia entre lecturas.

### ¿Cuántas anomalías hemos sembrado por sensor y cuántas detecta el IQR?

Hemos puesto una lectura anómala por cada sensor. Como tenemos cinco sensores, hay cinco anomalías en total.
No hemos hecho la detección con IQR.

### ¿Hemos utilizado asistentes de IA?

Sí. Hemos usado el modo *ask* para resolver dudas pequeñas.
Además, el archivo `GeneradorLecturas.java` fue generado completamente por la IA, el cual despues de su generación estuvimos intentado comprender.

## Preguntas de revisión

### 1. ¿Por qué todas las relaciones `@ManyToOne` son `LAZY`? ¿Qué problema introduce y cómo lo hemos resuelto?

Usamos `LAZY` para no cargar relaciones que no necesitamos y así evitar consultas y datos innecesarios.
El problema es que puede fallar el acceso a una relación cuando la sesión ya está cerrada, o generar consultas N+1 en los listados.
Para evitarlo, cargamos con `@EntityGraph` las relaciones que sí necesitamos mostrar.

### 2. ¿Por qué `Sensor` no tiene una `List<Lectura>`?

Sensor no tiene una `List<Lectura>` porque basta con la relación `@ManyToOne` desde `Lectura` hacia `Sensor`.
Consultamos las lecturas con `LecturaRepository` y, al borrar un sensor, las eliminamos explícitamente dentro de la misma transacción.

### 3. ¿Qué pasaría si quitáramos `@Transactional` del método que elimina un sensor?

Primero borramos sus lecturas y después el sensor. Sin `@Transactional`, podría borrarse solo una parte si ocurre un error.
Con la transacción, ambos borrados se guardan juntos o se deshacen juntos.

### 4. ¿Por qué la paginación de las lecturas válidas se hace en memoria y la del listado general en la base de datos?

La pregunta compara filtrar primero las lecturas válidas y paginarlas en memoria con paginar el listado general directamente en la base de datos.
En nuestro proyecto no hemos implementado ese filtro de lecturas válidas: sí añadimos el listado paginado y las consultas paginadas por sensor y por intervalo de fechas, usando `Pageable` en el repositorio.
Así, en lo que hicimos nosotros, tanto el listado general como esas consultas se filtran y paginan desde la base de datos.
Por lo tanto la respuesta a esta pregunta no la tenemos muy clara.

**Autores:** Daniel Díaz Campoy y Mirian González Rodríguez.
