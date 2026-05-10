# Docker Deployment

Docker Compose is the local and single-host runtime layer. Ansible uses the same Compose files for server deployment.

Files:

```text
deploy/docker/Dockerfile
deploy/docker/compose.yaml
deploy/docker/compose.local.yaml
deploy/docker/.env.example
deploy/nginx/conf.d/default.conf
```

Create a local environment file:

```bash
cp deploy/docker/.env.example deploy/docker/.env
```

Start the local stack:

```bash
docker compose \
  --env-file deploy/docker/.env \
  -f deploy/docker/compose.yaml \
  -f deploy/docker/compose.local.yaml \
  up -d --build
```

Run migrations as a one-off process:

```bash
docker compose \
  --env-file deploy/docker/.env \
  -f deploy/docker/compose.yaml \
  -f deploy/docker/compose.local.yaml \
  run --rm migrator
```

Scale processes on one host:

```bash
docker compose \
  --env-file deploy/docker/.env \
  -f deploy/docker/compose.yaml \
  -f deploy/docker/compose.local.yaml \
  up -d --build \
  --scale api=2 \
  --scale worker=2 \
  --scale outbox-processor=1
```

Useful URLs after local startup:

```text
http://localhost:8080/health
http://localhost:8080/docs
http://localhost:15672
```

RabbitMQ local credentials come from `deploy/docker/.env`.

Do not commit `deploy/docker/.env`.

