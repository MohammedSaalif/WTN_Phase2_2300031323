# Viva and live demo script
1. Problem: agents/owners need a central listing platform; customers need searchable homes and visit requests.
2. Show architecture, separate service ports, Eureka dashboard and route through gateway.
3. Log in as agent, create Vijayawada 2BHK rental with map coordinates and upload a genuine allowed image.
4. Register a customer. Search Vijayawada, filter BHK 2 and RENT; wait for projection if necessary.
5. Open details and map, send enquiry and schedule future half-hour slot. Repeat same slot to show conflict.
6. Log in as agent, view own leads, respond, confirm visit. Reopen customer notifications and show confirmation.
7. Log in as administrator and inspect user/listing/enquiry/visit counts. Mark listing rented as agent and verify search disappears; show deal records via MySQL.
8. Demonstrate 401 unauthenticated, 403 cross-agent edit, Kafka topics and circuit-breaker recovery.
9. Show unit-test reports, actual REST evidence, schema and SQL. Show genuine screenshots only when captured.

### Five viva questions
- Why database-per-service? It prevents tight persistence coupling; each bounded context owns its own data.
- How is JWT checked? Gateway and services verify HMAC signature/expiry, and each service checks authenticated role and resource ownership.
- Why Kafka for search? It lets Property own writes while Search serves an eventual-consistency projection optimized for filters.
- What happens if PropertyService fails? Feign calls fail; the circuit opens after failures and returns HTTP 503 instead of creating invalid records; it later probes in HALF_OPEN.
- How do we prevent double bookings? A unique agent/slot key in MySQL ensures one request per half-hour even under concurrent submissions, and cancellation clears that key.
