# Day 26: Angular Components and Data Binding

**Concepts:** Interpolation, property binding, event binding and ngModel.

## Exercises and implementation
1. StudentComponent provides the profile.
2. `{{ student.name }}` and other expressions interpolate values.
3. `[value]`, `[disabled]` and class bindings reflect properties.
4. `(click)="increase()"` handles a button event.
5. `[(ngModel)]` keeps the edited name, department and marks in sync.
6. The profile shows roll, department, marks and pass/fail; the roll field is read-only.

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
Change the profile name, select a department, edit the marks and click Add one mark. The profile should update immediately.

## Output and screenshots
See the actual checks below. Postman UI verification remains pending where applicable; no screenshots are fabricated.




<!-- angular-evidence-start -->

### Verification evidence

Actual Angular production build passed (Angular 22.3.4, Node 24.24.0). [Build evidence](verification.txt).

Actual sandboxed Chromium/Playwright localhost browser test passed. [Execution details](verification.txt).

![Actual Chromium UI: 01-live-data-binding](screenshots/01-live-data-binding.png)

<!-- angular-evidence-end -->

## Explain it in your own words
1. **What is interpolation?** It renders a component expression into text.
2. **What does property binding do?** It writes the expression to a DOM/component property.
3. **What is event binding?** It calls a component method or changes state when an event happens.
4. **What is two-way binding?** The UI and component value update each other.
5. **Why import FormsModule?** It supplies ngModel and template-driven form directives.
