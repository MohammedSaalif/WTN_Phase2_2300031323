# WTN Phase 2 — Implementation & verification report

**Date:** 29 December 2026 (IST)  
**Student:** Mohammed Saalif Udyawar · 2300031323 · Batch 1  
**Status:** All 32 required lab implementations and the EstateBridge capstone source prepared. All 32 lab compilation/build checks and all nine capstone backend application package checks passed. This is **not** a fully verified submission until the explicitly listed integrated runs and genuine Postman graphical evidence are captured.

## Overview

- 32 lab directories (Day-01–33, intentionally excluding Day-23).
- 29 genuine Chromium PNGs: 11 from React labs, 15 from Angular labs, 3 from partial capstone frontend checks.
- 19 Postman collections including capstone; import and execute against actual local services.
- All 9 capstone backend Spring Boot service applications compiled/packaged; 14 backend tests passed, 0 failures/errors/skips. React frontend Vite production build passed and six validation tests passed.
- Actual MySQL 8.4.10 offline initialization and schema/seed SELECT checks verified 5 lab schemas (02–06), 18 schemas (08–13), 3 Angular integration schemas (31–33), and 7 capstone schemas (10 tables, 3 fictional listings and required uniqueness indexes). Offline checks are not live Spring-to-MySQL CRUD.
- Real Kafka 4.4.0 broker published and consumed the same message; Eureka registered all three lab services UP. These checks do not prove the full DB-backed event workflow.
- No genuine Postman UI screenshots were captured. Newman execution evidence is supplementary, not a substitute.
- No remote commits/pushes were made. Original Git history retained; subsequent local commits contain the AI-assisted implementations and verified evidence.

## Lab-by-lab status

| Day / folder | Actual verification achieved | Remaining evidence or limitations |
|---|---|---|
| [Day-01-Spring-REST](Lab-Practice-Exercises/Day-01-Spring-REST/README.md) | Java CRUD build + JUnit 1 pass; actual HTTP 10 checks; repeatable Newman 14 requests, 30 assertions, zero failures | Postman Desktop screenshots pending |
| [Day-02-Spring-Data-JPA](Lab-Practice-Exercises/Day-02-Spring-Data-JPA/README.md) | Maven build; real offline MySQL DDL + seed SQL verified | Live JPA/MySQL REST and Postman GUI pending |
| [Day-03-JPA-Advanced](Lab-Practice-Exercises/Day-03-JPA-Advanced/README.md) | Maven build; real MySQL joins for department/address/student-course | Live JPA pagination, JPQL and API integration + GUI pending |
| [Day-04-Exception-Handling](Lab-Practice-Exercises/Day-04-Exception-Handling/README.md) | Maven build; 4 real standalone MVC/unit tests; offline MySQL SQL | Live MySQL/REST and Postman GUI pending |
| [Day-05-Spring-Testing](Lab-Practice-Exercises/Day-05-Spring-Testing/README.md) | Maven build; 6 real JUnit/Mockito unit tests; offline SQL; integration test compiled | MySQL-dependent MockMvc integration + GUI pending |
| [Day-06-OpenAPI](Lab-Practice-Exercises/Day-06-OpenAPI/README.md) | Maven build, Springdoc source, offline SQL | Actual Swagger UI/API and Postman GUI pending |
| [Day-07-Intro-Microservices](Lab-Practice-Exercises/Day-07-Intro-Microservices/README.md) | Spring Boot monolith built/launched; 8 real Newman requests/assertions passed; invalid dependency HTTP checks | GUI screenshots pending |
| [Day-08-Monolith-to-Microservices](Lab-Practice-Exercises/Day-08-Monolith-to-Microservices/README.md) | 3 Maven modules built, all three processes answered HTTP on expected ports; real offline separate MySQL schemas | Live DB API/GUI pending |
| [Day-09-Spring-Cloud-Eureka-Feign](Lab-Practice-Exercises/Day-09-Spring-Cloud-Eureka-Feign/README.md) | Reactor built, real Eureka server/dashboard and registry listed all 3 services UP | Feign live data flow + GUI pending |
| [Day-10-API-Gateway](Lab-Practice-Exercises/Day-10-API-Gateway/README.md) | Full reactor Maven package passed, gateway configuration implemented; offline SQL | Live discovery routing/DB data and GUI pending |
| [Day-11-Resilience4J](Lab-Practice-Exercises/Day-11-Resilience4J/README.md) | Full reactor Maven package; real Resilience4J state-machine unit test passed with mocked Feign; offline SQL | Full live failure scenario with actual database-backed services + GUI pending |
| [Day-12-Kafka](Lab-Practice-Exercises/Day-12-Kafka/README.md) | Full reactor build, 3 unit tests; actual Kafka 4.4 broker topic and exact produced/consumed message; offline schemas | Full Student/Marks DB-backed Kafka integration + GUI pending |
| [Day-13-GenAI-Backend-Mini-Project](Lab-Practice-Exercises/Day-13-GenAI-Backend-Mini-Project/README.md) | Full backend mini-project Maven reactor BUILD SUCCESS; 10 unit tests passed, actual GenAI responses logged and offline SQL verified | Live integrated MySQL/Feign/gateway/Kafka and Postman GUI pending |
| [Day-14-React-Setup](Lab-Practice-Exercises/Day-14-React-Setup/README.md) | Production build, component test, HTTP, real Chromium UI screenshot passed | No outstanding cloud-covered verification |
| [Day-15-React-Components](Lab-Practice-Exercises/Day-15-React-Components/README.md) | Production build, component test, HTTP, real Chromium UI screenshot passed | No outstanding cloud-covered verification |
| [Day-16-React-Props-State](Lab-Practice-Exercises/Day-16-React-Props-State/README.md) | Production build, component test, HTTP, real Chromium UI screenshot passed | No outstanding cloud-covered verification |
| [Day-17-React-Events-Refs-Lifecycle](Lab-Practice-Exercises/Day-17-React-Events-Refs-Lifecycle/README.md) | Production build, component test, HTTP, real Chromium UI screenshot passed | No outstanding cloud-covered verification |
| [Day-18-React-Forms](Lab-Practice-Exercises/Day-18-React-Forms/README.md) | Production build, validation/component tests, HTTP and actual Chromium screenshot passed | No outstanding cloud-covered verification |
| [Day-19-React-HOC-RenderProps](Lab-Practice-Exercises/Day-19-React-HOC-RenderProps/README.md) | Production build and actual Chromium passed after displayName fix; latest component test passed | No outstanding cloud-covered verification |
| [Day-20-React-Context-Router](Lab-Practice-Exercises/Day-20-React-Context-Router/README.md) | Production build, component tests, HTTP, real Chromium UI screenshot passed | No outstanding cloud-covered verification |
| [Day-21-React-Routing-NodeJS](Lab-Practice-Exercises/Day-21-React-Routing-NodeJS/README.md) | React/Node app build, live Node API and real browser integration; Newman 3 assertions passed; genuine screenshot | Postman Desktop screenshots pending |
| [Day-22-React-Backend-Integration](Lab-Practice-Exercises/Day-22-React-Backend-Integration/README.md) | Maven/JUnit and React build; Newman 14 requests and 30 assertions; actual browser CRUD using live Spring backend, 3 genuine screenshots | Postman Desktop screenshots pending |
| [Day-24-TypeScript](Lab-Practice-Exercises/Day-24-TypeScript/README.md) | TypeScript compilation and actual execution; sample student output verified | No outstanding cloud-covered verification |
| [Day-25-Angular-CLI](Lab-Practice-Exercises/Day-25-Angular-CLI/README.md) | Angular production build and actual Chromium UI test/screenshot passed | No outstanding cloud-covered verification |
| [Day-26-Angular-Data-Binding](Lab-Practice-Exercises/Day-26-Angular-Data-Binding/README.md) | Angular production build and real browser name/marks interactions; screenshot | No outstanding cloud-covered verification |
| [Day-27-Angular-Directives-Pipes](Lab-Practice-Exercises/Day-27-Angular-Directives-Pipes/README.md) | Angular production build and real browser filter/pipes; screenshots | No outstanding cloud-covered verification |
| [Day-28-Angular-Component-Communication](Lab-Practice-Exercises/Day-28-Angular-Component-Communication/README.md) | Angular production build and real browser component communication; screenshot | No outstanding cloud-covered verification |
| [Day-29-Angular-Lifecycle](Lab-Practice-Exercises/Day-29-Angular-Lifecycle/README.md) | Angular production build and real lifecycle browser test; screenshot | No outstanding cloud-covered verification |
| [Day-30-Angular-Services-DI](Lab-Practice-Exercises/Day-30-Angular-Services-DI/README.md) | Angular production build, service CRUD logic and actual browser interaction; screenshots | No outstanding cloud-covered verification |
| [Day-31-Angular-Routing-REST](Lab-Practice-Exercises/Day-31-Angular-Routing-REST/README.md) | Angular production build; real Chromium verifies routing/dynamic ID, invalid form and actual backend-unavailable state; JPA backend package, real offline SQL | Live MySQL CRUD/HTTP integration, Postman GUI pending |
| [Day-32-Angular-Forms](Lab-Practice-Exercises/Day-32-Angular-Forms/README.md) | Angular production build; actual Chromium template-driven and reactive form validations; JPA backend package, real offline MySQL seed SQL | Actual live form submission through MySQL API and Postman GUI pending |
| [Day-33-Angular-Material](Lab-Practice-Exercises/Day-33-Angular-Material/README.md) | Angular Material production build; actual Chromium dashboard/dialog validation and API-unavailable state; JPA backend package, real offline MySQL seed SQL | Live database-backed CRUD and Postman GUI pending |

## Capstone status

| Phase | Source / actual verification | Remaining |
|---|---|---|
| C1 | Architecture, schemas, API/event contracts, all folder structure; real offline MySQL checks | Review against live demo |
| C2 | Eureka, gateway, auth and user applications packaged; Eureka startup log; auth 6 tests incl. JWT | Live gateway/user DB integration and full service registration |
| C3 | Property service packaged; ownership test; actual schema | Live listing/image CRUD |
| C4 | Search/enquiry/visit modules packaged; projection, circuit and visit tests | Live search index updates/enquiry/site-visit with persisted records |
| C5 | Kafka/notifications/Feign/Resilience4J code compiled, unit tests passed; genuine broker transport tested separately | Actual integrated event/notification and service-down path |
| C6 | Vite build, six frontend validation tests, genuine Chromium search/registration validation and protected-route screens | Authenticated live application workflows with real services |
| C7 | 14 backend JUnit/Mockito/MockMvc tests passed; OpenAPI annotations/deps | Live Swagger and every real API/401/403 check |
| C8 | Real acceptance smoke script and synthetic local test data setup provided | Execute full Vijayawada 2BHK/customer-agent-admin scenario, fix discovered bugs |
| C9 | README, architecture, ER, API/events/testing/demo docs, 33-request Postman collection, SQL and genuine partial browser screenshots | Required graphical Postman and successful end-to-end demo evidence |

## Submission next steps

Follow [VERIFICATION_GUIDE.md](VERIFICATION_GUIDE.md) and the capstone README. The managed cloud environment permits MySQL offline initialization but rejects its required server UNIX socket, even after a scoped retry. It therefore could not run networked MySQL-backed service acceptance. Postman Desktop could not be controlled in the current setup. Do not claim those workflows or screenshots were verified. Use a compatible local machine to complete live DB and GUI tests. No external public tunnel was created.

AI assistance was permitted and disclosed. No fabricated screenshots, invented test results or copied tutorial projects. Semantics and exact scope are documented by individual READMEs; use their viva questions to prepare.
