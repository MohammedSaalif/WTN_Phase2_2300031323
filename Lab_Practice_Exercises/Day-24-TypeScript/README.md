# Day 24: TypeScript Fundamentals

**Concepts:** TypeScript types, arrays, loops, functions, class inheritance and interfaces.

## Exercises and implementation
1. Install project dependencies with npm; TypeScript is pinned to a compiler-supported version.
2. Variables `course`, `isLabActive`, and `total` demonstrate string, boolean and number; `students` is a typed array. `average()` and the loops calculate results.
3. `Student` defines typed properties, constructor, `passed()` and `details()`.
4. `Student extends Person` and calls `super()`.
5. `Assessed` is the contract for marks and passing criteria.
6. Three student instances are printed by the for-of loop.

## How to run

```bash
npm install
npm run build
npm start
```

## Screens and expected behavior
Run `npm start` after `npm run build`. Actual verified TypeScript 6.0.3 output: three rows, total 193.50, average 64.50, and 2 passed students.

## Output and screenshots
See the actual checks below. Postman UI verification remains pending where applicable; no screenshots are fabricated.




<!-- angular-evidence-start -->

### Verification evidence

TypeScript 6.0.3 compilation and Node execution passed. [Console output](verification.txt).

Graphical evidence not yet captured.

<!-- angular-evidence-end -->

## Explain it in your own words
1. **What does a type annotation do?** The compiler checks the intended value type before runtime.
2. **Why use an interface?** It defines a contract without providing an implementation.
3. **What does extends mean?** A subclass inherits base-class members.
4. **Why call super()?** It invokes the parent constructor before accessing the subclass instance.
5. **How does filter work?** It creates an array of elements matching a predicate.
