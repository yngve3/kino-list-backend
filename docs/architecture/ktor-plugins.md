# Selected Ktor Plugins

This document preserves the plugin set selected during project generation. The current codebase is intentionally minimal, so not every item listed here is configured in the application skeleton yet.

API-facing plugins:

- `AutoHeadResponse` for automatic `HEAD` responses.
- `CORS` for browser client access rules.
- `CallId` for request correlation.
- `CallLogging` for HTTP request logging.
- `Compression` for response compression.
- `ContentNegotiation` for request/response serialization.
- `DefaultHeaders` for default response headers.
- `ForwardedHeaders` for reverse proxy headers.
- `OpenAPI` for OpenAPI document serving.
- `RequestValidation` for HTTP request validation.
- `Resources` for type-safe routing where useful.
- `StatusPages` for exception-to-response mapping.
- `Swagger` for Swagger UI.
- `kotlinx.serialization` as the initial serialization stack.

OpenAPI documentation file:

- `kinolist/api/src/main/resources/documentation.yaml`

Documentation endpoints:

- `GET /docs` serves Swagger UI.
- `GET /docs/documentation.yaml` serves the OpenAPI YAML used by Swagger UI.

Operational and integration plugins:

- `AsyncAPI` for event/API documentation later.
- `Cohort` for actuator-style operational endpoints.
- `Exposed` as the Kotlin SQL/database DSL.
- `Koin` for dependency injection.
- `MicrometerMetrics` for metrics.
- `RabbitMQ` for event broker integration.
- `RateLimiting` for API rate limiting.

Architecture notes:

- PostgreSQL is the database. Exposed is only the Kotlin DSL/persistence tool.
- RabbitMQ should be reached through the outbox flow for business events: application processes write outbox rows in the same database transaction, and `outbox-processor` publishes them later.
- Generated sample routes, H2 schema creation, and demo RabbitMQ publishing are not architectural examples for this project.
- Plugins should be enabled in the module that owns the concern. For example, HTTP plugins belong in `api`, while RabbitMQ publishing belongs in `outbox-processor`.
