# Kafka events
Four topics, one partition each in this instructional demo; keys are aggregate IDs to preserve order for one aggregate. Data is JSON text. Message:
```json
{"eventId":"<unique-id>","kind":"VISIT_CONFIRMED","recipients":[3],"message":"Site visit confirmed","data":{"id":7,"propertyId":1,"customerId":3,"agentId":2,"scheduledAt":"2027-01-01T10:00","status":"CONFIRMED"}}
```
- user-events: USER_REGISTERED, user profile only (password hash/token never transmitted), consumed independently by profile and notification services. Stable event ID for repeat bootstrap.
- property-events: PROPERTY_UPSERTED with complete property projection; PROPERTY_DELETED with ID. Only search consumes it.
- enquiry-events: ENQUIRY_OPEN/RESPONDED/CLOSED; notification consumer receives recipient and display message.
- visit-events: VISIT_REQUESTED/CONFIRMED/CANCELLED; notification consumer stores the recipient message.

Each consumer has its own group and starts at earliest on a fresh group. The notification table's (event_id,user_id) unique key makes ordinary retries idempotent. Search projection upsert/delete is idempotent for ordered events. Producer waits for broker acknowledgement and returns 503 when unavailable. A production system should use a transactional outbox for durable atomic event delivery, plus dead letter/retry handling.
