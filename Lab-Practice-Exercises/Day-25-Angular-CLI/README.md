# Day 25: Angular Overview and Angular CLI

**Concepts:** Angular CLI, component architecture and a standalone application.

## Exercises and implementation
1. Use Node.js and the project-local Angular CLI. `npm exec -- ng version` prints tool versions.
2. Create and start the Angular application with the local CLI configuration.
3. `src/main.ts` bootstraps AppComponent, `src/app` contains components, `src/assets` serves static files, and `angular.json` defines builder targets.
4. HeaderComponent, FooterComponent, HomeComponent and StudentComponent are composed by AppComponent in `src/app/app.component.ts`.

## How to run

Requires Node.js compatible with Angular 22, e.g. Node 24.24.0, and npm. Angular CLI and build tools are local dependencies.
```bash
npm install
npm exec -- ng version
npm run build
npm start
```
Open http://localhost:4200.

## Screens and expected behavior
The home and student panels should display a welcome message and Ananya Sharma’s student record; the header and footer remain visible.

## Output and screenshots
See the actual checks below. Postman UI verification remains pending where applicable; no screenshots are fabricated.




<!-- angular-evidence-start -->

### Verification evidence

Actual Angular production build passed (Angular 22.3.4, Node 24.24.0). [Build evidence](verification.txt).

Actual sandboxed Chromium/Playwright localhost browser test passed. [Execution details](verification.txt).

![Actual Chromium UI: 01-student-portal](screenshots/01-student-portal.png)

<!-- angular-evidence-end -->

## Explain it in your own words
1. **What is Angular CLI?** It scaffolds projects and runs build, serve, and generation commands.
2. **What does bootstrapApplication do?** It starts a standalone root component.
3. **What is a selector?** It identifies the HTML element where a component is rendered.
4. **What is angular.json for?** It configures project targets and assets.
5. **Why separate components?** It improves reuse and gives each part a focused responsibility.
