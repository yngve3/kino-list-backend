# Modules

The Gradle build root is the repository root. The actual Kotlin module directories are located under `kinolist/`.

`api` is the Ktor HTTP API process. It owns routes, request/response DTOs, validation, OpenAPI later, and mapping to application/domain types.

`worker` is the background synchronization process. Provider ingestion, normalization, merge orchestration, database writes, and outbox event creation will start here.

`outbox-processor` is the RabbitMQ publishing process. It should read unpublished outbox rows, publish events, and update retry/published metadata without business logic.

`migrator` is the one-off database migration process.

`list-engine` is the pure Kotlin list construction engine. It should stay independent from Ktor, Exposed, RabbitMQ, and transport DTOs.

`shared-kernel` contains small stable domain primitives shared across modules.

`common` contains technical shared helpers such as configuration, logging, clock, and serialization support when they are needed.
