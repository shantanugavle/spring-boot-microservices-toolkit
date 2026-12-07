# Architecture

```mermaid
flowchart LR
 Client --> Controller[Order REST controller]
 Controller --> Service[Order service]
 Service --> Store[ConcurrentHashMap]
```

The map atomically associates each key with a request and generated order ID. Identical replays return the original order; different payloads conflict. This is process-local only: restarting loses state, multiple replicas do not share state, and keys never expire. The API has no authentication and must not be exposed publicly as-is. A production implementation would require persistent storage, tenant-scoped keys, expiration, authentication, resource limits and transactional guarantees.

ShippingStrategy is a standalone example of interchangeable behavior; it is not wired into the order API yet. Kafka and other distributed patterns are future work.
