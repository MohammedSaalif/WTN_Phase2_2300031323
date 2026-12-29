# Database design
All cross-context IDs are references, not cross-schema foreign keys. A service never directly reads or modifies another service's schema. Actual SQL is in `database/schema.sql`; `database/data.sql` seeds three fictional listings plus search projections only on a fresh demo setup with the demo agent ID 2.

```mermaid
erDiagram
 ACCOUNT ||--|| PROFILE : "user-events"
 ACCOUNT ||--o{ PROPERTY : owns
 PROPERTY ||--o{ PROPERTY_IMAGE : contains
 PROPERTY ||--o{ DEAL_RECORD : records
 PROPERTY ||--|| SEARCH_LISTING : "property-events"
 SEARCH_LISTING ||--o{ SEARCH_IMAGE : projects
 PROPERTY ||--o{ ENQUIRY : relates
 PROPERTY ||--o{ VISIT : schedules
 ACCOUNT ||--o{ ENQUIRY : sends
 ACCOUNT ||--o{ VISIT : requests
 ACCOUNT ||--o{ NOTIFICATION : receives
 ACCOUNT { bigint id PK
 string email UK
 string password_hash
 string role }
 PROFILE { bigint id PK
 string name
 string role }
 PROPERTY { bigint id PK
 bigint agent_id
 string city
 int bhk
 decimal price
 string purpose
 string status }
 PROPERTY_IMAGE { bigint property_id FK
 string filename }
 DEAL_RECORD { bigint id PK
 bigint property_id
 string status
 decimal price }
 SEARCH_LISTING { bigint id PK
 string city
 int bhk
 decimal price }
 SEARCH_IMAGE { bigint property_id FK
 string url }
 ENQUIRY { bigint id PK
 bigint property_id
 bigint customer_id
 bigint agent_id
 string status }
 VISIT { bigint id PK
 bigint property_id
 bigint customer_id
 bigint agent_id
 datetime scheduled_at
 string slot_key UK
 string status }
 NOTIFICATION { bigint id PK
 string event_id
 bigint user_id
 boolean is_read }
```

Unique rules: account email, agent half-hour visit slot (NULL when cancelled so MySQL releases the reservation), notification (event ID, user ID). Image tables reference their own parent row.
