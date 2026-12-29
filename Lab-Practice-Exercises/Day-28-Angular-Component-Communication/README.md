# Day 28: Nested Components and Component Communication

**Concepts:** ParentChild communication, @Input, @Output and EventEmitter.

## Exercises and implementation
1. ParentComponent manages the student array; ChildComponent presents a selection button.
2. The parent passes each student via `[student]` into StudentCardComponent and ChildComponent `@Input`.
3. ChildComponent emits `selected`; StudentCard forwards it; the parent handles `select($event)`.
4. StudentCardComponent displays the reusable student summary.
5. The parent loops through three cards and updates the selected student message.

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
Click Select Divya, Ramesh, or Noor; the parent should display the corresponding student and ID.

## Output and screenshots
See the actual checks below. Postman UI verification remains pending where applicable; no screenshots are fabricated.




<!-- angular-evidence-start -->

### Verification evidence

Actual Angular production build passed (Angular 22.3.4, Node 24.24.0). [Build evidence](verification.txt).

Actual sandboxed Chromium/Playwright localhost browser test passed. [Execution details](verification.txt).

![Actual Chromium UI: 01-child-selection](screenshots/01-child-selection.png)

<!-- angular-evidence-end -->

## Explain it in your own words
1. **What is @Input?** A way to receive data from a parent component.
2. **What is @Output?** It exposes events from a child to its parent.
3. **What is EventEmitter?** It emits a typed component event.
4. **Why use a reusable card?** It avoids repeating the markup for each student.
5. **What is $event?** The value emitted by the child event.
