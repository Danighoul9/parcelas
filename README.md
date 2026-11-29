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
| `GET` | `/parcelas?q={nombre}&tipo={tipo}` | Lista y filtra parcelas por nombre y tipo de cultivo |
| `GET` | `/parcelas/nueva` | Abre el formulario para crear una parcela |
| `POST` | `/parcelas` | Crea o actualiza una parcela |
| `GET` | `/parcelas/{id}` | Muestra el detalle de una parcela |
| `GET` | `/parcelas/{id}/editar` | Abre el formulario para editar una parcela |
| `POST` | `/parcelas/eliminar/{id}` | Elimina una parcela |

### Sensores

| Método | Ruta | Función |
| :--- | :--- | :--- |
| `GET` | `/sensors?q={nombre}&tipo={tipo}` | Lista y filtra sensores por nombre y tipo |
| `GET` | `/sensors/new` | Abre el formulario para crear un sensor |
| `POST` | `/sensors` | Crea o actualiza un sensor |
| `GET` | `/sensors/{id}` | Muestra el detalle de un sensor |
| `GET` | `/sensors/update/{id}` | Abre el formulario para editar un sensor |
| `POST` | `/sensors/delete/{id}` | Elimina un sensor |

### Producciones

| Método | Ruta | Función |
| :--- | :--- | :--- |
| `GET` | `/producciones?producto={producto}&calidad={calidad}` | Lista y filtra producciones por producto y calidad |
| `GET` | `/producciones/nueva` | Abre el formulario para registrar una producción |
| `POST` | `/producciones` | Crea o actualiza una producción |
| `GET` | `/producciones/{id}` | Muestra el detalle de una producción |
| `GET` | `/producciones/{id}/editar` | Abre el formulario para editar una producción |
| `POST` | `/producciones/eliminar/{id}` | Elimina una producción |

Ejemplos de filtros: `/parcelas?q=olivar&tipo=OLIVAR`, `/sensors?tipo=HUMEDAD` y `/producciones?producto=ACEITUNA&calidad=EXTRA`. Los valores disponibles dependen de las opciones de cada formulario.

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
