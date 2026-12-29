# Gateway API contract
Base URL: `http://localhost:8080/api`. JSON except multipart uploads and image reads. Public routes require no token; authenticated routes use `Authorization: Bearer <token>`.

Method | Path | Access | Request/response
---|---|---|---
POST | /auth/register | Public | name,email,password,role CUSTOMER/AGENT, ownerType OWNER/AGENT optional; 201 profile
POST | /auth/login | Public | email,password; 200 token,id,name,email,role,ownerType
GET | /users/me | Authenticated | current profile; may briefly return 503 before Kafka projection catches up
GET | /users | ADMIN | list profiles
GET | /properties | AGENT/ADMIN | own listings/all listings
GET | /properties/{id} | Public | full property
POST | /properties | AGENT | full property input; 201 property
PUT | /properties/{id} | owner/ADMIN | full property input; 200 property; reopen closed listing first
PATCH | /properties/{id}/status | owner/ADMIN | status AVAILABLE/SOLD/RENTED, matching purpose
DELETE | /properties/{id} | owner/ADMIN | 204; emits deletion event
POST | /properties/{id}/images | owner/ADMIN | multipart file JPEG/PNG/WebP up to 5 MB; 201 {url}
GET | /properties/{id}/images/{filename} | Public | file bytes with image media type
GET | /search | Public | query city,locality,bhk,type,purpose,minPrice,maxPrice,page,size,sort; {content,totalElements,totalPages,number,size}
POST | /enquiries | CUSTOMER | propertyId,message; 201 enquiry
GET | /enquiries | Authenticated | own customer/agent records or all for ADMIN
PATCH | /enquiries/{id}/status | owner/ADMIN | customer closes; agent/admin respond or close
GET | /enquiries/circuit | AGENT/ADMIN | {state}
POST | /visits | CUSTOMER | propertyId,scheduledAt (ISO local India datetime, :00/:30); 201 visit
GET | /visits | Authenticated | own customer/agent records or all ADMIN
PATCH | /visits/{id}/status | owner/ADMIN | customer cancels; agent/admin confirm/cancel
GET | /visits/circuit | AGENT/ADMIN | {state}
GET | /notifications | Authenticated | own notifications only
PATCH | /notifications/{id}/read | recipient | mark read; return notification

Property input: title,description,city,locality,address,lat,lng,bhk,type APARTMENT/HOUSE/PLOT/COMMERCIAL,purpose SALE/RENT,price. Output adds id,agentId,status and image URL array. Price is monthly INR for rent or total INR for sale. Visit scheduling uses local India time (not UTC). CANCELLED frees the agent slot.

Status: 400 invalid data, 401 missing/invalid credentials, 403 role/ownership, 404 not found, 409 duplicate records/slot conflicts, 413 oversized file, 503 unavailable dependency. Business errors use {"status":n,"message":"..."}; gateway/security may return a bare status for rejected auth. The frontend must handle both.

OpenAPI UI (development only) at http://localhost:8081/swagger-ui/index.html through port 8087 respectively with each service on its own port; API JSON at /v3/api-docs. The bearer token can be attached in Postman. Eureka dashboard at http://localhost:8761.
