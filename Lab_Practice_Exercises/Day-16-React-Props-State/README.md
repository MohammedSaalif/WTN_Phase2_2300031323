# Day-16: React Props and State
**Concepts:** props, useState, controlled inputs, derived state

## Exercises
- **1.** StudentCard accepts id, name, department and marks as separate props.
- **2.** Counter uses functional state updates and Reset.
- **3.** MarksCalculator validates three marks (0–100), computes total and average; pass if every subject is at least 35.
- **4.** Student Search filters five records by ID, name or department using state.

## Run
Node 24.15+ LTS (or Node 22.22.2+) and npm. In this folder:
```sh
npm install
npm run dev
```
Open http://localhost:5116. To validate independently:
```sh
npm run build
npm test
```


## Expected screens and behavior
Increment count; enter 60, 70, 80 → total 210, average 70.00, Pass. Enter 20 on any subject → Fail. Search Mira shows only the Mira card.

## Execution and screenshots
See `verification.txt` for the actual build/test output if present. The actual Chromium browser test output is saved in `browser-verification.txt`. Postman graphical UI screenshots, where required, remain pending; no such evidence is fabricated.

## Explain it in your own words
1. **What are props?** Read-only values passed by a parent.
2. **What is useState?** A hook returning state and a setter.
3. **Why use functional increment?** It uses the latest previous state.
4. **Why validate empty marks?** Number of an empty string is zero, which would otherwise mislead.
5. **Is filtered list another state?** No, it is derived from the query and source data.

## Actual browser evidence
Generated directly from the tested running application using Chromium.

![01-browser-verified](screenshots/01-browser-verified.png)
