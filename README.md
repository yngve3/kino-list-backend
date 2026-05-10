# Kinolist

Kinolist is a Kotlin/Ktor backend for building movie-related ranked lists from typed filters and scoring rules.

The project uses external movie metadata providers such as TMDb to retrieve movie information, localized titles, posters, artwork, genres, ratings, and search results.

The backend aggregates and processes metadata to generate dynamic movie lists and discovery feeds.

This README is the project entry point. Detailed notes live in `docs/` and should be updated as architectural decisions become concrete.

Repository layout:

```text
kinolist/   Kotlin/Gradle multi-module project
deploy/     deployment assets, including nginx-related files later
ansible/    inventories, playbooks, and roles later
docs/       architecture notes and decisions
scripts/    repository-level helper scripts if needed
```

Gradle can be synchronized from the repository root. The actual module directories live under `kinolist/`.

```bash
./gradlew projects
./gradlew build
./gradlew :api:run
./gradlew :worker:run
./gradlew :outbox-processor:run
./gradlew :migrator:run
```

Documentation:

- [Agent instructions](AGENTS.md)
- [Modules](docs/architecture/modules.md)
- [Process model](docs/architecture/process-model.md)
- [Selected Ktor plugins](docs/architecture/ktor-plugins.md)
- [Docker deployment](docs/deployment/docker.md)
- [Ansible deployment](docs/deployment/ansible.md)
- [Ansible Vault](docs/deployment/vault.md)
- [Nginx](docs/deployment/nginx.md)
