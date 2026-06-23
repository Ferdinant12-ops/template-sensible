# Proyecto Sensibo Climate Control - Device Registry API

Guia paso a paso para construir, desde cero, un RESTful API en Spring Boot que da soporte al
registro de dispositivos (Device) de Sensibo, aplicando Domain-Driven Design, arquitectura por
capas (domain, application, interfaces, infrastructure), patron CQRS y los patrones
Resource/Assembler, organizado en los bounded contexts `registry` y `shared`.

> [!NOTE]
> Reemplace `pc2nrcucode` por el nombre real de su proyecto (por ejemplo `pc211990u20241a290`) y
> `u<codigo>` por su codigo de estudiante (por ejemplo `u20241a290`). El package raiz sera
> `com.sensibo.platform.u<codigo>`.

## Requisitos previos

- JDK (Java 21 o superior).
- Maven 3.9+ (o el wrapper `mvnw` incluido).
- PostgreSQL 16+ instalado y en ejecucion.
- Un IDE como IntelliJ IDEA.
- Postman, cURL o Swagger UI para probar el endpoint.

## 1. Creacion del proyecto

A continuacion se detallan las instrucciones para crear el proyecto con Spring Initializr. Mas
informacion en: https://start.spring.io/

> [!TIP]
> **Primer paso (recomendado):** use el siguiente enlace, que abre Spring Initializr ya
> preconfigurado con todas las bibliotecas necesarias (Spring Web, Spring Data JPA, Validation,
> PostgreSQL Driver, Lombok, DevTools y SpringDoc OpenAPI). Solo presione **GENERATE** para
> descargar el proyecto base:
>
> https://start.spring.io/#!type=maven-project&language=java&platformVersion=4.0.6&packaging=jar&configurationFileFormat=properties&jvmVersion=26&groupId=com.sensibo.platform&artifactId=pc211990u202610123&packageName=com.sensibo.platform.u202610123&dependencies=data-jpa,validation,web,devtools,postgresql,lombok,springdoc-openapi
>
> Antes de generar, **reemplace** en el formulario el `Artifact` (`pc211990u202610123`) y el
> `Package name` (`com.sensibo.platform.u202610123`) por los suyos: `pc2nrcucode` y
> `com.sensibo.platform.u<codigo>`.

Si prefiere configurarlo manualmente, **ingresar** a https://start.spring.io/ y **configurar** los
siguientes valores:

```
Project:      Maven
Language:     Java
Group:        com.sensibo.platform
Artifact:     pc2nrcucode
Name:         pc2nrcucode
Package name: com.sensibo.platform.u<codigo>
Packaging:    Jar
```

**Agregar** las siguientes dependencias:

```
Spring Web
Spring Data JPA
Validation
PostgreSQL Driver
Lombok
Spring Boot DevTools
```

**Generar** y **descomprimir** el proyecto, luego **abrirlo** en el IDE.

### 1.1. Agregar dependencias adicionales al pom.xml

**Agregar** dentro de `<dependencies>` la dependencia de OpenAPI (Swagger UI) y la de `pluralize`
(necesaria por la estrategia de nombres de base de datos). Si uso el enlace preconfigurado del
primer paso, SpringDoc OpenAPI ya esta incluido y solo necesita agregar `pluralize`:

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.6.0</version>
</dependency>
<!-- Pluralize: usada por la estrategia de nombres snake-case + plural -->
<dependency>
    <groupId>io.github.encryptorcode</groupId>
    <artifactId>pluralize</artifactId>
    <version>1.0.0</version>
</dependency>
```

## 2. Creacion de la base de datos

**Cargar** pgAdmin (o la consola `psql`) y **crear** la base de datos y el esquema:

```sql
CREATE DATABASE sensibo;
```

**Conectarse** a la base `sensibo` y **crear** el esquema:

```sql
CREATE SCHEMA IF NOT EXISTS sensibo;
```

> [!IMPORTANT]
> Hibernate crea automaticamente las tablas, pero **no crea esquemas**. Por eso el esquema
> `sensibo` debe crearse manualmente una sola vez.

## 3. Configuracion de application.properties

**Reemplazar** el contenido de `src/main/resources/application.properties`:

```properties
spring.application.name=pc2nrcucode

# Spring DataSource Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/sensibo
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver

# Spring Data JPA Configuration
spring.jpa.database=postgresql
spring.jpa.show-sql=true

# Spring Data JPA Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.open-in-view=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.default_schema=sensibo
spring.jpa.hibernate.naming.physical-strategy=com.sensibo.platform.u<codigo>.shared.infrastructure.persistence.jpa.configuration.strategy.SnakeCaseWithPluralizedTablePhysicalNamingStrategy

# Puerto de escucha del API
server.port=8096

# Valores tomados desde el pom.xml
documentation.application.description=@project.description@
documentation.application.version=@project.version@

# Bundles de mensajes i18n
spring.messages.basename=messages
spring.messages.encoding=UTF-8
```

> [!NOTE]
> Cambie `postgres/postgres` por sus credenciales reales de PostgreSQL.

## 4. Estructura de paquetes

**Crear** la siguiente estructura de paquetes dentro de
`src/main/java/com/sensibo/platform/u<codigo>`:

```markdown
- 📂 registry
  - 📂 application
    - 📁 commandservices
    - 📂 internal
      - 📁 commandservices
      - 📁 queryservices
    - 📁 queryservices
  - 📂 domain
    - 📂 model
      - 📁 aggregates
      - 📁 commands
      - 📁 queries
      - 📁 valueobjects
    - 📁 repositories
  - 📂 infrastructure
    - 📂 persistence
      - 📂 jpa
        - 📁 adapters
        - 📁 assemblers
        - 📁 converters
        - 📁 entities
        - 📁 repositories
  - 📂 interfaces
    - 📂 rest
      - 📁 resources
      - 📁 transform
- 📂 shared
  - 📂 application
    - 📁 result
  - 📂 domain
    - 📂 model
      - 📁 aggregates
  - 📂 infrastructure
    - 📂 documentation/openapi/configuration
    - 📂 i18n/configuration
    - 📂 persistence/jpa/configuration/strategy
    - 📂 persistence/jpa/entities
  - 📂 interfaces
    - 📂 rest
      - 📁 resources
      - 📁 transform
```

## 5. Bounded Context Shared

El contexto `shared` contiene los elementos base reutilizables por otros bounded contexts. Debe
seguir las especificaciones del proyecto de ejemplo Learning Center Platform.

### 5.1. Result y ApplicationError (application/result)

**Crear** `Result.java`: un tipo sellado (sealed interface) que modela el resultado de una
operacion, ya sea exito (`Success`) o fallo (`Failure`), con metodos `map`, `flatMap` y `recover`.

**Crear** `ApplicationError.java`: un record con `code`, `message` y `details`, mas factory methods
`validationError`, `notFound`, `businessRuleViolation`, `conflict` y `unexpected`.

### 5.2. AbstractDomainAggregateRoot (domain/model/aggregates)

**Crear** la clase base abstracta para todos los aggregate roots, que extiende
`AbstractAggregateRoot` de Spring Data para soportar eventos de dominio.

### 5.3. AuditableAbstractPersistenceEntity (infrastructure/persistence/jpa/entities)

**Crear** la clase base abstracta `@MappedSuperclass` con `@EntityListeners(AuditingEntityListener.class)`
que aporta los campos `id` (autogenerado), `createdAt` (`@CreatedDate`) y `updatedAt`
(`@LastModifiedDate`). Asi el aggregate root es auditable.

### 5.4. SnakeCaseWithPluralizedTablePhysicalNamingStrategy (infrastructure/persistence/jpa/configuration/strategy)

**Crear** la estrategia de nombres fisicos que convierte los nombres a snake_case y pluraliza los
nombres de tabla (usa la libreria `pluralize`). Esto aplica de forma automatica las convenciones de
base de datos.

### 5.5. OpenApiConfiguration (infrastructure/documentation/openapi/configuration)

**Crear** la configuracion de OpenAPI (titulo, descripcion, version, servidor en
`http://localhost:8096`) para que Swagger UI documente el API.

### 5.6. LocaleConfiguration (infrastructure/i18n/configuration)

**Crear** el `AcceptHeaderLocaleResolver` con idioma por defecto Ingles y soporte para Ingles y
Espanol, para resolver el idioma desde el header `Accept-Language`.

### 5.7. Interfaces REST compartidas (interfaces/rest)

**Crear**:
- `resources/ErrorResource.java`: record de respuesta de error (`code`, `message`, `details`).
- `resources/MessageResource.java`: record para respuestas simples.
- `transform/ErrorResponseAssembler.java`: traduce un `ApplicationError` a una respuesta HTTP
  localizada, eligiendo el status correcto segun el codigo de error.
- `transform/ResponseEntityAssembler.java`: traduce un `Result` a `ResponseEntity` (exito o error).
- `GlobalExceptionHandler.java`: `@RestControllerAdvice` que captura las excepciones
  (`MethodArgumentNotValidException`, `IllegalArgumentException`, `RuntimeException`, `Exception`)
  y las convierte en respuestas consistentes.

## 6. Bounded Context Registry - Domain

### 6.1. Value Objects (domain/model/valueobjects)

**Crear** los siguientes value objects, cada uno validando sus reglas en el constructor compacto:

- `SensiboUserId` (record de `Long`): obligatorio, no nulo, mayor que cero.
- `SerialNumber` (record de `String`): UUID valido, autogenerado con `UUID.randomUUID()`.
- `MacAddress` (record de `String`): obligatorio, formato hexadecimal `AA:BB:CC:DD:EE:FF`.
- `Version` (record de `String`): obligatorio, formato `X.Y.Z`.
- `DeviceTypes` (enum): valores `SMART_AC_CONTROLLER(1)`, `ROOM_SENSOR(2)`,
  `AIR_QUALITY_MONITOR(3)`, `DOOR_WINDOW_SENSOR(4)`, con metodos `fromValue` y `fromString`.

### 6.2. Commands y Queries (domain/model)

**Crear** `commands/CreateDeviceCommand.java`: record con los datos del device. Valida en el
constructor compacto: campos obligatorios, `modelName` maximo 50 caracteres e `installationDate`
no posterior a la fecha actual.

**Crear** `queries/GetDeviceById.java`: record con `deviceId`, validando que no sea nulo ni negativo.

### 6.3. Aggregate Device (domain/model/aggregates)

**Crear** `Device.java`: el aggregate root que extiende `AbstractDomainAggregateRoot<Device>`, con
sus atributos como value objects y un constructor que recibe el `CreateDeviceCommand`.

### 6.4. Repository (domain/repositories)

**Crear** `DeviceRepository.java`: la interface del repositorio del dominio con `save`, `findById`
y `existsBySerialNumberAndMacAddress`.

## 7. Bounded Context Registry - Application (CQRS)

**Crear**:
- `commandservices/DeviceCommandService.java`: interface con `handle(CreateDeviceCommand)`.
- `queryservices/DeviceQueryService.java`: interface con `handle(GetDeviceById)`.
- `internal/commandservices/DeviceCommandServiceImpl.java`: `@Service` que aplica la regla de
  negocio (no permitir dos device con el mismo serialNumber y macAddress) y persiste el device.
- `internal/queryservices/DeviceQueryServiceImpl.java`: `@Service` que delega la consulta al
  repositorio.

## 8. Bounded Context Registry - Infrastructure (persistencia)

**Crear**:
- `entities/DevicePersistenceEntity.java`: entidad JPA `@Entity @Table(name = "devices")` que
  extiende `AuditableAbstractPersistenceEntity`. Cada value object se mapea con un `@Convert`.
- `converters/`: un `AttributeConverter` por cada value object (`SensiboUserId`, `SerialNumber`,
  `MacAddress`, `Version`).
- `repositories/DevicePersistenceRepository.java`: `JpaRepository<DevicePersistenceEntity, Long>`
  con `existsBySerialNumberAndMacAddress`.
- `assemblers/DevicePersistenceAssembler.java`: convierte entre el aggregate de dominio y la
  entidad de persistencia.
- `adapters/DeviceRepositoryImpl.java`: `@Repository` que implementa `DeviceRepository` sobre
  Spring Data JPA.

> [!IMPORTANT]
> La anotacion `@Table(name = "devices")` es clave: sin ella, la estrategia de nombres pluraliza el
> nombre de la clase y la tabla se llamaria `device_persistence_entities` en lugar de `devices`.

## 9. Bounded Context Registry - Interfaces (REST)

**Crear**:
- `resources/CreateDeviceResource.java`: record del request (sin `id` ni `serialNumber`, pues son
  autogenerados).
- `resources/DeviceResource.java`: record del response con `id`, `serialNumber` (String),
  `deviceType` (String), `modelName`, `macAddress` (String), `firmwareVersion` (String),
  `installationDate` y `roomLocation`.
- `transform/CreateDeviceCommandFromResourceAssembler.java`: construye el command desde el resource
  y genera el `serialNumber`.
- `transform/DeviceResourceFromEntityAssembler.java`: construye el response desde el aggregate.
- `DevicesController.java`: `@RestController` en `/api/v1/devices` con una operacion `POST` que
  registra el device y retorna HTTP 201 con el recurso creado, o el error correspondiente.

## 10. Bundles de mensajes i18n

**Crear** en `src/main/resources` los archivos `messages.properties` (Ingles) y
`messages_es.properties` (Espanol) con las claves de error usadas por el `ErrorResponseAssembler`,
por ejemplo:

```properties
error.validation.message=Validation failed
error.conflict.message=Resource conflict
error.device-conflict.message=A device with the same serial number and MAC address is already registered
```

## 11. Clase principal

**Agregar** la anotacion `@EnableJpaAuditing` a la clase principal `Pc2nrcucodeApplication` (ademas
de `@SpringBootApplication`) para activar la auditoria de fechas de creacion y actualizacion.

## 12. Ejecucion

**Ejecutar** el proyecto desde el IDE o con el wrapper:

```bash
./mvnw spring-boot:run
```

El API quedara disponible en `http://localhost:8096` y la documentacion Swagger en
`http://localhost:8096/swagger-ui.html`.

## 13. Probar el endpoint

**Enviar** un `POST` a `http://localhost:8096/api/v1/devices` con el siguiente body
(`Content-Type: application/json`):

```json
{
  "userId": 1,
  "deviceType": "SMART_AC_CONTROLLER",
  "modelName": "Sensibo Air Pro",
  "macAddress": "AA:BB:CC:DD:EE:FF",
  "firmwareVersion": "2.1.0",
  "installationDate": "2025-01-15",
  "roomLocation": "Living Room"
}
```

Respuesta esperada (HTTP 201 Created):

```json
{
  "id": 1,
  "serialNumber": "8f14e45f-ceea-467a-9c2a-1d2b3c4d5e6f",
  "deviceType": "SMART_AC_CONTROLLER",
  "modelName": "Sensibo Air Pro",
  "macAddress": "AA:BB:CC:DD:EE:FF",
  "firmwareVersion": "2.1.0",
  "installationDate": "2025-01-15",
  "roomLocation": "Living Room"
}
```

Ejemplo con cURL (use `Accept-Language: en` o `es` para localizar los mensajes de error):

```bash
curl -X POST http://localhost:8096/api/v1/devices \
  -H "Content-Type: application/json" \
  -H "Accept-Language: en" \
  -d '{
    "userId": 1,
    "deviceType": "SMART_AC_CONTROLLER",
    "modelName": "Sensibo Air Pro",
    "macAddress": "AA:BB:CC:DD:EE:FF",
    "firmwareVersion": "2.1.0",
    "installationDate": "2025-01-15",
    "roomLocation": "Living Room"
  }'
```

## 14. Verificar la persistencia

**Consultar** la tabla en el esquema `sensibo`:

```sql
SELECT * FROM sensibo.devices;
```

Las columnas estaran en snake_case (`user_id`, `device_type`, `serial_number`, `mac_address`,
`firmware_version`, `installation_date`, `room_location`, `created_at`, `updated_at`).

## Author

- Incognito
