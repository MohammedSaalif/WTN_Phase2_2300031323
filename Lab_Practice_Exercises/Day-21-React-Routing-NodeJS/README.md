# Day-21: Routing Transitions and NodeJS
**Concepts:** nested/dynamic routes, HTTP, modules, npm, file system, Buffers, Streams

## Exercises
- **1.** StudentLayout contains an Outlet to render child routes while preserving student navigation.
- **2.** StudentDetails reads useParams id, locates its record and shows not found where appropriate.
- **3.** NavLink and Link navigate pages without reload.
- **4.** server/server.js creates a real Node HTTP server on 3021 using node:http.
- **5.** ES modules import Node APIs; npm scripts start apps; Buffer calculates UTF-8 payload size; createReadStream pipes the JSON file; readFile retrieves one student.
- **6.** GET /students returns JSON records and GET /students/:id returns one record; React Node API page fetches actual records through a Vite proxy.

## Run
Node 24.15+ LTS (or Node 22.22.2+) and npm. In this folder:
```sh
npm install
npm run dev
```
Open http://localhost:5121. To validate independently:
```sh
npm run build
npm test
```
Start the real Node backend in a second terminal: `npm run server`.
Run its HTTP integration test independently with `npm run test:server`.
`npm` manages dependencies and runs named scripts.

## Expected screens and behavior
Home, /students, /students/103 and /node. The Node API is GET http://localhost:3021/students with JSON array; /students/103 returns Mira Desai; /students/999 gives 404.

## Execution and screenshots
See `verification.txt` for the actual build/test output if present. The actual Chromium browser test output is saved in `browser-verification.txt`. Postman graphical UI screenshots, where required, remain pending; no such evidence is fabricated.

## Explain it in your own words
1. **What is Outlet?** A marker for the active child route.
2. **What is useParams?** A hook that gets dynamic URL segment values.
3. **What is an ES module?** A file exposing or importing values with import/export.
4. **What is a Buffer?** Binary data with byte length; useful for HTTP payloads.
5. **Why stream a file?** A stream sends chunks without holding the entire file in memory.

For genuine frontend integration with the running Node HTTP server:
```sh
DAY21_LIVE=1 VITE_NODE_API_BASE=http://127.0.0.1:3021/students npm test
```

## Actual browser evidence
Generated directly from the tested running application using Chromium.

![01-browser-verified](screenshots/01-browser-verified.png)
