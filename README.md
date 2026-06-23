# Sensibo Climate Control - Device Registry API

RESTful API that supports the registration of new Sensibo devices in the platform. It is built
following Domain-Driven Design, a layered architecture (domain, application, interfaces,
infrastructure), the CQRS pattern and the Resource/Assembler patterns, organized into the
`registry` and `shared` bounded contexts.

## Author

- Incognito

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL
- SpringDoc OpenAPI (Swagger UI)
- Project Lombok
- Maven

## Domain

A `Device` is an auditable aggregate root of the `registry` bounded context with the following
attributes: `userId` (SensiboUserId), `deviceType` (DeviceTypes), `modelName` (String),
`serialNumber` (SerialNumber), `macAddress` (MacAddress), `firmwareVersion` (Version),
`installationDate` (Date) and `roomLocation` (String).

### Device types

| Id | Name |
|----|----------------------|
| 1  | SMART_AC_CONTROLLER  |
| 2  | ROOM_SENSOR          |
| 3  | AIR_QUALITY_MONITOR  |
| 4  | DOOR_WINDOW_SENSOR   |

### Business rules

- Two devices cannot be registered with the same serial number and the same MAC address.
- The MAC address must follow the standard hexadecimal format (for example AA:BB:CC:DD:EE:FF).
- The firmware version must follow a dotted numeric format (for example 2.1.0).
- The user id is mandatory, not null and greater than zero.
- The serial number is an auto-generated UUID.
- The model name is mandatory with a maximum of 50 characters.
- The installation date is mandatory and cannot be after the current date.

## Endpoint

- `POST /api/v1/devices`: registers a new device. The `id` and `serialNumber` are auto-generated.
  The `deviceType` is provided as a string and must match the name of one of the supported device
  types. On success it returns HTTP 201 with the created device resource; on error it returns the
  appropriate HTTP status and an error message in the response body.

Error and validation messages support localization (i18n) in English (EN, EN-US) and Spanish
(ES, ES-PE) through the `Accept-Language` request header.

## Configuration

- Listening port: `8096`
- Database: PostgreSQL, schema `sensibo`
- API documentation: `http://localhost:8096/swagger-ui.html`

Configure the datasource credentials in `src/main/resources/application.properties` before running.

## Running

```bash
./mvnw spring-boot:run
```

## Testing the endpoint

`POST http://localhost:8096/api/v1/devices`

Request body (`Content-Type: application/json`). The `id` and `serialNumber` are not sent because
they are auto-generated:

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

Successful response (HTTP 201 Created):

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

Example using cURL (use the `Accept-Language` header to localize error messages, `en` or `es`):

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
