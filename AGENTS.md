# AGENTS.md

These instructions apply to the whole repository.

## Work Rules

Do not write or change code without an explicit user request. By default, analyze the task, describe options, and propose a plan before implementation.

Follow this file before general framework recommendations. If this file conflicts with generic advice, this file wins.

Keep changes scoped. Do not introduce new frameworks, abstractions, modules, or patterns unless they solve a concrete project need.

Do not use generated Ktor starter code as an architectural example. The initial generated project was only a bootstrap artifact.

## Repository Structure

The intended repository layout is:

```text
root/
  kinolist/
    api/
    worker/
    outbox-processor/
    migrator/
    list-engine/
    shared-kernel/
    common/

  deploy/
  ansible/
  docs/
  scripts/
```

`kinolist/` is the Kotlin/Gradle multi-module project.

The Gradle build root is the repository root so IDEs can synchronize the whole repository. Module project directories are mapped to `kinolist/*` from root `settings.gradle.kts`.

Each runnable process and each shared library is a separate Gradle module:

- `api`
- `worker`
- `outbox-processor`
- `migrator`
- `list-engine`
- `shared-kernel`
- `common`

Do not introduce `apps/` and `modules/` wrapper directories unless the user explicitly asks for that restructuring.

## Module Responsibilities

`api` is the Ktor HTTP API process. It owns routes, request/response DTOs, request validation, OpenAPI/Swagger, authentication later, and mapping between HTTP models and application/domain models.

`worker` is the background synchronization process. Provider ingestion, normalization, merge orchestration, database writes, and outbox event creation belong here.

`outbox-processor` reads unpublished events from the outbox table, publishes them to RabbitMQ, and updates publishing/retry metadata. It must not contain business logic.

`migrator` is a separate one-off migration process. Database schema changes should be managed through an explicit migration tool such as Flyway or Liquibase, not through application startup schema creation.

`list-engine` is the pure Kotlin list construction engine. It must stay independent from Ktor, Exposed, RabbitMQ, JSON DTOs, HTTP concerns, and infrastructure.

`shared-kernel` contains only small stable domain primitives shared across modules: IDs, value objects, small enums, and common domain errors. Do not turn it into a dumping ground.

`common` contains technical shared utilities: config helpers, logging helpers, clock/time abstractions, serialization helpers, and common technical wrappers when needed. Domain concepts do not belong here.

## Architecture Principles

Use DDD-style boundaries and Clean Architecture principles where they fit the project.

Domain logic must not depend on Ktor, Exposed, RabbitMQ, HTTP DTOs, JSON serialization, provider clients, or deployment code.

Keep HTTP DTOs separate from domain models.

Keep persistence models and Exposed table definitions outside pure domain modules.

External providers are replaceable data sources. User requests should read from local PostgreSQL data, not call external movie APIs directly.

PostgreSQL is the database. Exposed is a Kotlin SQL/database DSL and persistence tool, not the database itself.

RabbitMQ is the initial event broker. Do not add Kafka unless the user explicitly requests it.

Business events should use the outbox pattern: write the domain data and outbox event in the same database transaction, then publish from `outbox-processor`.

## 12-Factor App Requirements

Follow the 12-factor app principles.

Configuration must come from the environment or deployment configuration, not hardcoded local assumptions.

Runnable applications must be stateless. Correctness must not depend on local in-memory state.

The intended process model is:

```text
api: N replicas
worker: M replicas
outbox-processor: K replicas
migrator: one-off per release
```

Replica counts belong to deployment configuration, not Kotlin code.

Logs should be written to standard output/error unless a deployment-specific logging setup requires otherwise.

Workers must be concurrency-safe and preferably idempotent. Use database locks, leases, queues, unique constraints, or equivalent mechanisms to avoid duplicated processing across replicas.

The outbox processor should be designed for horizontal scaling, eventually using batch locking such as `FOR UPDATE SKIP LOCKED`.

## Deployment Guidance

Docker Compose is the current runtime layer for local, dev, and prod single-host deployments.

Ansible provisions Docker hosts, renders environment files, runs the migrator as a one-off process, and starts the Compose stack.

Nginx runs as part of the Compose stack and proxies HTTP traffic to the `api` service.

Use Ansible Vault for real secrets in `dev` and `prod`. Do not commit decrypted `vault.yml` files or vault password files.

Do not add systemd Java service units unless the deployment model is explicitly changed away from Docker Compose.

## Kotlin DSL Guidance

Prefer Kotlin DSLs where they improve clarity and fit the existing architecture:

- Gradle Kotlin DSL for build configuration.
- Ktor routing/configuration DSL in `api`.
- Koin DSL if dependency injection is used.
- Exposed DSL for SQL/query construction in infrastructure modules.
- Internal domain builders and test builders when they make typed construction clearer.

If extra support code is needed to keep an important API expressive and type-safe as Kotlin DSL, it is acceptable after an explicit implementation request.

Do not store user-defined formulas or published list definitions as raw Kotlin code. Persist them as typed, serializable data such as JSON/expression trees/versioned definitions. Kotlin DSL may be used as a builder over those structures in code and tests.

Prefer clear typed models over stringly typed maps.

## Gradle Guidance

Use Gradle as the source of truth for JVM build, test, run, packaging, dependency management, and module wiring.

Run Gradle from the repository root:

```bash
./gradlew build
./gradlew :api:run
./gradlew :worker:run
```

Use `api(project(...))` only when dependency types are part of a module's public API.

Use `implementation(project(...))` when the dependency is internal to the module implementation.

Keep Gradle modules cohesive and avoid circular dependencies.

## Testing Guidance

When adding tests, first inspect existing tests of the same type.

Use the existing test style, structure, naming, and mocking approach.

Do not introduce new testing patterns without a concrete need.

Scale test coverage to risk: narrow changes need focused tests, shared behavior needs broader verification.

## Coding Style

Use Kotlin idioms: sealed interfaces/classes, value classes, data classes, and extension functions where useful.

Keep code simple and consistent with the surrounding module.

Avoid over-engineering. If the current code is simple, the new solution should also be simple.

Use explicit names instead of vague generic abstractions.

Do not put future capabilities into the MVP unless they are needed to preserve a clear boundary.

Maintain readability and architectural consistency over cleverness.
