# SmartTraffic API

A Spring Boot REST API / backend gateway built for an intelligent traffic light hackathon. It acts as the central hub between **camera clients** (e.g., Python computer vision scripts), a **PLC** (traffic light controller), and monitoring/analytics clients.

## Features

- **Camera Integration** — Receives vehicle counts and Base64-encoded snapshots for two cameras (`1` and `2`), persists counts for analytics, and exposes the current traffic light state so cameras know when to count.
- **PLC Coordination** — Provides current vehicle counts and AI mode status to the PLC, accepts updated red/green cycle timings and light state, and stores cycle history.
- **Traffic Analytics** — Aggregates historical vehicle counts by day and by hour, computes average green/red/full-cycle durations, and queries the most frequent light state.
- **In-Memory Real-Time State** — Tracks the latest camera counts, Base64 frames, active AI flag (`activarIA`, enabled by default), light state, and current timings in `SmartTrafficState`.
- **Interactive API Docs & DB Console** — Includes Swagger UI (via `springdoc-openapi`) and the H2 web console out of the box.
- **Permissive CORS** — Configured globally (`/**`) for all origins, headers, and standard HTTP methods (`GET`, `POST`, `PUT`, `DELETE`, `OPTIONS`).
- **Preloaded Sample Data** — Seeds sample camera and PLC records for **September 25, 2025** on startup via `DataInitializer`.

## Tech Stack

- **Java** 21
- **Spring Boot** 3.5.6 (`spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`, `spring-boot-starter-test`)
- **Database**: H2 in-memory database (runtime default) + PostgreSQL driver included for external DB setups
- **API Documentation**: Springdoc OpenAPI / Swagger UI (`2.5.0`)
- **Boilerplate Reduction**: Lombok
- **Build Tool**: Maven Wrapper (`mvnw` / `mvnw.cmd`)
- **Tunneling**: `ngrok.exe` is included in the repository root for exposing the local API on Windows during demos/testing

## Architecture

```mermaid
flowchart LR
    Cam["Camera Client (e.g., Python)"] -->|"POST counts / images"| API["SmartTraffic API (Spring Boot)"]
    API -->|"GET light state"| Cam
    PLC["PLC Controller"] -->|"GET counts & AI flag"| API
    API -->|"POST timings & state"| PLC
    Client["Client / Dashboard"] -->|"GET latest data & analytics / POST AI toggle"| API
    API --> State["SmartTrafficState (In-Memory)"]
    API --> DB[("H2 / PostgreSQL (JPA)")]
```

### Project Structure

```text
src/main/java/com/hack/on/demo/SmartTraffic/
├── SmartTrafficApplication.java      # Spring Boot entry point
├── config/
│   ├── CorsConfig.java               # Global CORS configuration
│   └── OpenApiConfig.java            # Swagger / OpenAPI metadata
├── controller/
│   ├── CamaraController.java         # /api/camaras endpoints
│   ├── PlcController.java            # /api/plc endpoints
│   └── AnalyticsController.java      # /api/analytics endpoints
├── dto/                              # Request and response DTOs
├── model/entity/
│   ├── DatosCamera.java              # JPA entity -> table: data_camera
│   └── DatosPlc.java                 # JPA entity -> table: data_plc
├── repository/
│   ├── DatosCamaraRepository.java    # Native SQL queries for camera analytics
│   └── DatosPlcRepository.java       # Native SQL queries for PLC analytics
└── service/
    ├── CamaraService.java
    ├── PlcService.java
    ├── AnalyticsService.java
    ├── SmartTrafficState.java        # Singleton holding real-time state
    └── DataInitializer.java          # Seeds sample records on startup
```

## Getting Started

### Prerequisites

- **JDK 21** or higher
- No separate Maven installation is required (use the included Maven Wrapper)

### Run Locally

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

> **Note:** `server.port` is set to `80` in `src/main/resources/application.properties`. On Linux/macOS (or if port `80` is already in use on Windows), run on an alternative port:
>
> ```bash
> ./mvnw spring-boot:run -Dspring-boot.run.arguments="--server.port=8080"
> ```

### Build & Test

```bash
# Windows
.\mvnw.cmd clean package

# Linux / macOS
./mvnw clean package
```

### Useful URLs (Default Port `80`)

| Service | URL |
| :--- | :--- |
| Swagger UI | `http://localhost/swagger-ui.html` |
| OpenAPI JSON | `http://localhost/v3/api-docs` |
| H2 Console | `http://localhost/h2-console` |

## Configuration

Default settings in `src/main/resources/application.properties`:

| Property | Default Value | Description |
| :--- | :--- | :--- |
| `spring.application.name` | `SmartTraffic` | Application name |
| `server.port` | `80` | HTTP server port |
| `spring.datasource.url` | `jdbc:h2:mem:smarttrafficdb` | In-memory H2 JDBC URL |
| `spring.datasource.driver-class-name` | `org.h2.Driver` | JDBC driver |
| `spring.datasource.username` | `sa` | H2 console / DB username |
| `spring.datasource.password` | `password` | H2 console / DB password |
| `spring.jpa.hibernate.ddl-auto` | `update` | Automatic schema generation/update |
| `spring.jpa.show-sql` | `true` | Logs executed SQL statements |
| `spring.h2.console.enabled` | `true` | Enables the H2 web console |
| `spring.h2.console.path` | `/h2-console` | H2 console path |

### Exposing Locally with ngrok (Windows)

An `ngrok.exe` executable is included in the root directory. After starting the API (for example on port `80`), you can expose it externally for remote camera/PLC/mobile clients:

```powershell
.\ngrok.exe http 80
```

### Switching to PostgreSQL

The PostgreSQL JDBC driver is already included in `pom.xml`. To connect to PostgreSQL instead of H2, override the datasource properties (`spring.datasource.url`, `spring.datasource.driver-class-name`, `spring.datasource.username`, `spring.datasource.password`) and disable the H2 console.

Note that `DatosCamaraRepository` and `DatosPlcRepository` use **native SQL** functions (`DAY()`, `MONTH()`, `YEAR()`, `HOUR()`), which are H2-compatible and would need to be adapted (e.g., `EXTRACT(...)`) for PostgreSQL.

## API Reference

> **Boolean Convention for Traffic Light State:**
> - `true` = **RED** (`ROJO`)
> - `false` = **GREEN** (`VERDE`)

### Cameras — `/api/camaras`

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/camaras/estado-semaforo` | Returns a boolean indicating the current light state (`true` = red, cameras should count). |
| `POST` | `/api/camaras/conteo` | Saves a vehicle count record to the database and updates the in-memory count for camera `1` or `2`. |
| `POST` | `/api/camaras/upload-image` | Stores the latest Base64 image in memory for camera `1` or `2`. |
| `POST` | `/api/camaras/receive-data` | Combined endpoint that saves the vehicle count and updates the latest Base64 image in one call. |
| `GET` | `/api/camaras/latest-data/{cameraId}` | Returns the latest Base64 image, vehicle count, and `activarIA` flag for camera `1` or `2`. Returns `404` for other IDs or if no image has been uploaded yet. |

**Example — `POST /api/camaras/conteo`**

```json
{
  "numeroCoches": 12,
  "camara": 1
}
```

**Example — `POST /api/camaras/upload-image`**

```json
{
  "imagen": "<base64-encoded-image>",
  "camara": 1
}
```

**Example — `POST /api/camaras/receive-data` / `GET /api/camaras/latest-data/1`**

```json
{
  "camara": 1,
  "conteoCoches": 12,
  "base64Image": "<base64-encoded-image>",
  "activarIA": true
}
```

*(On `POST /api/camaras/receive-data`, only `camara`, `conteoCoches`, and `base64Image` are processed; `activarIA` is returned on `GET`.)*

### PLC — `/api/plc`

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/plc/solicitar-datos` | Returns the latest vehicle counts for cameras `1` and `2` along with the `activarIA` flag. |
| `POST` | `/api/plc/actualizar-tiempos` | Updates the current light state and green/red durations (in seconds) in memory and persists a record to `data_plc`. |
| `POST` | `/api/plc/set-ia-state` | Updates the global `activarIA` flag (defaults to `true`). |
| `GET` | `/api/plc/tiempos-actuales` | Returns the current green and red durations (in seconds). |

**Example — `GET /api/plc/solicitar-datos` response**

```json
{
  "numeroCochesCamara1": 12,
  "numeroCochesCamara2": 8,
  "activarIA": true
}
```

**Example — `POST /api/plc/actualizar-tiempos` body**

```json
{
  "estadoActual": false,
  "tiempoVerde": 35,
  "tiempoRojo": 25
}
```

**Example — `POST /api/plc/set-ia-state` body**

```json
true
```

**Example — `GET /api/plc/tiempos-actuales` response**

```json
{
  "tiempoVerde": 35,
  "tiempoRojo": 25
}
```

### Analytics — `/api/analytics`

All analytics endpoints require `month` and `year` query parameters. With the preloaded sample data, use `month=9&year=2025`.

| Method | Endpoint | Query Params | Response |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/analytics/traffic-by-day` | `month`, `year` | `[{ "day": 25, "totalVehicles": 279 }]` |
| `GET` | `/api/analytics/traffic-by-hour` | `month`, `year` | `[{ "hour": 8, "totalVehicles": 22 }, ...]` |
| `GET` | `/api/analytics/cycle-times` | `month`, `year` | `{ "averageGreenTime": 33.75, "averageRedTime": 30.0, "averageFullCycleTime": 63.75 }` |
| `GET` | `/api/analytics/most-frequent-state` | `month`, `year` | `[{ "state": "ROJO", "frequency": 2 }, ...]` *(see Known Issues)* |

Example request:

```bash
curl "http://localhost/api/analytics/traffic-by-hour?month=9&year=2025"
```

## Sample Data

On startup, `DataInitializer` inserts mock records dated **2025-09-25**:

- **21** `DatosCamera` records across cameras `1` and `2` (low morning traffic at `08:00`, midday peak at `12:00`, tapering afternoon traffic at `16:00`).
- **4** `DatosPlc` cycle records spanning `08:10` to `17:15`.

## Known Issues & Limitations

- **`GET /api/analytics/most-frequent-state` runtime error**: `DatosPlcRepository.findMostFrequentState` returns a `String` (`'ROJO'` or `'VERDE'`), while `AnalyticsService.getMostFrequentPlcState` casts `obj[0]` to `boolean`, causing a `ClassCastException` at runtime.
- **Volatile real-time state**: `SmartTrafficState` stores counts, timings, AI flag, and latest Base64 images in memory (not thread-safe and cleared on restart). The H2 database is also in-memory, so persisted analytics reset on restart.
- **Unconditional seed data**: `DataInitializer` runs on every startup; if switched to a persistent database, it will insert duplicate sample records each time.
- **Development-oriented security settings**: CORS allows `*` origins, the H2 console is enabled with default credentials (`sa` / `password`), and `server.port` is set to `80`.
- **Minor codebase notes**: `DatosCamera` maps its timestamp to column `fech_registro` (matching its native queries), and `PlcService` contains unused/duplicate autowired fields (`camaraService`, `plcRepository`).
- **Repository hygiene**: `ngrok.exe` is committed directly in the repository root.
