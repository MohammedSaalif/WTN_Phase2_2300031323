# Real Estate architecture
The React SPA sends bearer-authenticated requests to the Spring Cloud Gateway. The gateway validates signature and expiry and resolves the route to a registered service through Eureka. Each business service validates the token again; a controller uses the authenticated ID, not a user-supplied owner ID. Apache Kafka propagates events between bounded contexts, with one schema per business service.

```mermaid
flowchart LR
 UI[React SPA] --> GW[Gateway 8080]
 GW --> EU[Eureka 8761]
 GW --> AU[Auth 8081]
 GW --> US[User 8082]
 GW --> PR[Property 8083]
 GW --> SE[Search 8084]
 GW --> EN[Enquiry 8085]
 GW --> VI[Visit 8086]
 GW --> NO[Notification 8087]
 EN -->|Feign + circuit breaker| PR
 VI -->|Feign + circuit breaker| PR
 AU -->|user-events| K[(Kafka)]
 PR -->|property-events| K
 EN -->|enquiry-events| K
 VI -->|visit-events| K
 K --> US
 K --> SE
 K --> NO
 AU --> A[(real_auth)]
 US --> B[(real_users)]
 PR --> C[(real_properties)]
 SE --> D[(real_search)]
 EN --> E[(real_enquiry)]
 VI --> F[(real_visit)]
 NO --> G[(real_notifications)]
```

## Ownership
- Auth stores password hashes and signs HS256 JWTs; no role promotion on public registration.
- User stores a profile projection from registration events.
- Property owns listings, image metadata and local files; terminal sale/rent transitions write deal history.
- Search is a read model updated by property events. It is deliberately eventually consistent.
- Enquiry and visit use Feign to check live property availability. A circuit breaker returns a meaningful 503 rather than accepting an invalid request.
- Notification consumes customer/agent events idempotently by event ID and recipient. The UI retrieves notifications and offers refresh; no external mail is sent.
- In the demo, service ports, MySQL and Kafka are local-only. For production use TLS, isolated credentials per schema, signing-key rotation, a transactional outbox and stronger monitoring. The demo synchronously awaits Kafka acknowledgement, but database/Kafka commits are not a distributed atomic transaction.
