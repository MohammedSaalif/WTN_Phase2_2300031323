# Day 29: Angular Lifecycle Methods

**Concepts:** Lifecycle hooks, input changes and interval cleanup.

## Exercises and implementation
1. LifecycleComponent implements all eight syllabus hooks: ngOnChanges, ngOnInit, ngDoCheck, ngAfterContentInit, ngAfterContentChecked, ngAfterViewInit, ngAfterViewChecked and ngOnDestroy.
2. ngOnInit initializes records and starts a temporary interval.
3. ngOnChanges logs changes to the department input and filters the list.
4. ngOnDestroy clears the interval when the component is removed.
5. Each hook logs its name to the real browser developer console.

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
Open developer console. Click CSE or All, remove and remount the component. Expected: input change and lifecycle logs, followed by ngOnDestroy cleanup when removed.

## Output and screenshots
See the actual checks below. Postman UI verification remains pending where applicable; no screenshots are fabricated.




<!-- angular-evidence-start -->

### Verification evidence

Actual Angular production build passed (Angular 22.3.4, Node 24.24.0). [Build evidence](verification.txt).

Actual sandboxed Chromium/Playwright localhost browser test passed. [Execution details](verification.txt).

![Actual Chromium UI: 01-lifecycle-component](screenshots/01-lifecycle-component.png)

<!-- angular-evidence-end -->

## Explain it in your own words
1. **When does ngOnInit run?** Once after Angular initializes component inputs.
2. **What triggers ngOnChanges?** A changed input binding triggers it.
3. **Why avoid expensive ngDoCheck code?** It can run frequently during change detection.
4. **When are view hooks called?** After Angular initializes or checks its component view.
5. **Why clear a timer in ngOnDestroy?** It prevents background work and memory leaks after destruction.
