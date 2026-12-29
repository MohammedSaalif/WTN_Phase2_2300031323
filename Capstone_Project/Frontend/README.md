# EstateBridge — Capstone React Frontend

Original React/Vite application for the Wipro TalentNext Real Estate Property Management System. It uses the API gateway instead of mock records. The frontend stays independent of the service database schemas.

## Setup
1. Start the capstone infrastructure, discovery server, services and gateway in accordance with the parent Capstone README. The API gateway must listen on port 8080.
2. In this folder run npm install, npm test, and npm run dev.
3. Open http://127.0.0.1:5173. The Vite proxy forwards /api to the local gateway, so the browser sends credentials and requests only to the same-origin SPA path.
4. To check the production bundle, run npm run build, then npm run preview and open http://127.0.0.1:4173. The preview proxy provides the same API forwarding. For deployment, configure the host to serve the SPA history fallback and forward /api to the gateway.

## Pages and modules
- Public explore: search by city, locality, BHK, property type, purpose, budget, ascending/descending price and gateway pagination.
- Public details /properties/:id: current listing details, gallery, address, Leaflet map with OpenStreetMap tiles, conditional availability.
- Login and role-restricted registration: customer, agent, or property owner (an agent role with ownerType). Admin cannot be selected in public registration.
- Enquiries /enquiries and visits /visits: customers track their own enquiries/visits; agents respond and confirm/cancel requests. Server authorization remains authoritative.
- Agent /agent: create, update, delete owned listings, upload JPEG/PNG/WebP images, mark sale/rent completion and reopen, view leads and visits, live counts.
- Admin /admin: users/listings/enquiries/visits and counts queried at runtime.
- Notifications /notifications: status updates from backend, mark as read, refresh.
- Map data uses actual property coordinates and OpenStreetMap tiles (requires network); address remains visible if tiles fail.

Axios has a timeout, maps gateway errors to messages and clears sessions on expired JWT. A token is retained only in JavaScript memory, never localStorage, cookies or committed environment files. Refresh or closing the tab signs out; no long-lived token remains. Navigation guards are usability controls, not authorization: services enforce role and ownership. No secrets or fixed demo credentials are committed here.

## Verification
- npm test: node:test pure validation coverage (property coordinate and price validation, search filters/page, future visits, image paths, formatting).
- npm run build: Vite compilation. **Verified** with React 19.3.1, React Router 7.18.8 and Vite 8.4.6 (same versions as React labs). See [build log](evidence/vite-build-results.txt) and [six passing validation tests](evidence/unit-test-results.txt).
- Actual sandboxed Chromium browser check: public search rendered, reversed budget rejected, registration role choices and password mismatch validation checked, unauthorized agent/admin routes redirected to sign-in, and no JavaScript errors in these paths. See [browser test results](evidence/browser-smoke-results.txt). This does not verify live database/gateway acceptance. Optional repeat: install Playwright Core (npm install --no-save playwright-core), start npm run preview, set WTN_CHROMIUM_PATH to a local Chrome/Chromium executable, then run node tests/browser-smoke.cjs. The script exercises the real built app.
- Optional real gateway test: run WTN_SMOKE_CONFIRM=LOCAL_TEST_DB npm run test:gateway ONLY against your disposable local capstone DB. It creates unique customer/agent records and a 2BHK listing, checks actual search replication, property detail, scoped enquiries/visits, confirmation, Kafka-driven customer notification, mark read, 401/403. Provide local WTN_ADMIN_EMAIL and WTN_ADMIN_PASSWORD environment variables if admin verification is required; never commit or print them. This is not a browser or screenshot test.
- Browser acceptance: register customer and owner/agent; create a 2BHK Vijayawada property as agent; search as customer; open gallery/map; enquire and schedule future visit; sign back in as agent and confirm; sign in as customer and refresh notifications; sign in as seeded admin and inspect live dashboard counts. Capture genuine screenshots only after each working page is opened. No fabricated screenshot or execution claim is included.

## Viva
1. Why Vite proxy? The local frontend shares its origin for API calls and forwards requests to the actual gateway, removing unnecessary browser CORS complexity.
2. Why Context and Axios interceptor? The auth context holds role/session state; the interceptor supplies the access token automatically to gateway requests.
3. How is authorization enforced? Frontend route guards hide irrelevant menus, but backend role/ownership restrictions decide actual access.
4. Why does the search page not filter local records? The server search service owns the indexed data; the UI sends search query and page parameters to it.
5. How do visit updates appear? Agents patch visit status, the backend emits an event and notification service stores it; the customer reloads their notification list.

## Genuine browser evidence (partial frontend verification)
- [Search filter validation and unavailable-backend message](../screenshots/frontend-search-validation-backend-unavailable.png)
- [Registration validation](../screenshots/frontend-registration-validation.png)
- [Login redirect from a protected route](../screenshots/frontend-protected-route-login.png)

These are actual screenshots from the 1280×900 sandboxed Chromium run of the Vite production build, not generated mockups. Screens showing the backend error do not establish successful API integration. The acceptance journey and remaining authenticated screenshots must be captured against the real running MySQL/Kafka service stack.
