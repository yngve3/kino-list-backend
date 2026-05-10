# Process Model

Kinolist follows the 12-factor process model: runnable applications are stateless processes, configured by the environment, and scaled horizontally by deployment configuration.

Expected process types:

```text
api: N replicas
worker: M replicas
outbox-processor: K replicas
migrator: one-off per release
```

Correctness must not rely on local in-memory state. Worker jobs should be idempotent and concurrency-safe through database locks, leases, queues, or equivalent mechanisms. The outbox processor should later use batch locking such as `FOR UPDATE SKIP LOCKED`.
