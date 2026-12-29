# Day 27: Angular Directives and Pipes

**Concepts:** Structural control flow, attribute directives and built-in pipes.

## Exercises and implementation
1. The template uses `@if`, `@for (...; track student.id)`, and `@switch` with department-based content.
2. Traditional syntax used `*ngIf="condition"`, `*ngFor="let student of students"`, and `[ngSwitch]` with case directives. Modern control flow replaces them in this version; the older syntax is documented for comparison.
3. `[ngClass]` selects pass/fail and `[ngStyle]` sets border color.
4. UpperCasePipe, LowerCasePipe, DatePipe, CurrencyPipe and DecimalPipe display values.
5. A department select filters the list; MECH demonstrates an empty state.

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
Choose CSE, ECE, IT, MECH and All. The list should show matching students and formatted dates/fees/marks.

## Output and screenshots
See the actual checks below. Postman UI verification remains pending where applicable; no screenshots are fabricated.




<!-- angular-evidence-start -->

### Verification evidence

Actual Angular production build passed (Angular 22.3.4, Node 24.24.0). [Build evidence](verification.txt).

Actual sandboxed Chromium/Playwright localhost browser test passed. [Execution details](verification.txt).

![Actual Chromium UI: 01-filtered-list-and-pipes](screenshots/01-filtered-list-and-pipes.png)

![Actual Chromium UI: 02-empty-state](screenshots/02-empty-state.png)

<!-- angular-evidence-end -->

## Explain it in your own words
1. **Why track by student ID?** Angular can reuse DOM nodes when list items change.
2. **How is @if different from *ngIf?** The newer syntax is a built-in control-flow block, rather than a structural directive.
3. **What does ngClass do?** It conditionally adds/removes CSS classes.
4. **What does a pipe do?** Transforms display values without mutating the original object.
5. **Why filter department data?** To display only records matching the user’s selected criteria.
