# Day-15: React Components and JSX
**Concepts:** component composition, props, lists

## Exercises
- **1.** `components.jsx` defines Header, Footer, StudentList, StudentDetails.
- **2.** `App.jsx` composes header, list and footer.
- **3.** StudentCard composes StudentDetails using a student object.
- **4.** `students.js` provides five records; StudentList maps them to cards with stable ID keys.

## Run
Node 24.15+ LTS (or Node 22.22.2+) and npm. In this folder:
```sh
npm install
npm run dev
```
Open http://localhost:5115. To validate independently:
```sh
npm run build
npm test
```


## Expected screens and behavior
Five named cards, each with ID, department and marks.

## Execution and screenshots
See `verification.txt` for the actual build/test output if present. The actual Chromium browser test output is saved in `browser-verification.txt`. Postman graphical UI screenshots, where required, remain pending; no such evidence is fabricated.

## Explain it in your own words
1. **What is component composition?** Building a larger UI by combining smaller components.
2. **Why use a key?** To identify list elements across renders.
3. **What is a functional component?** A function that returns JSX.
4. **Where is data stored?** In students.js and passed as props.
5. **Why reuse StudentCard?** It avoids repeating the same display markup.

## Actual browser evidence
Generated directly from the tested running application using Chromium.

![01-browser-verified](screenshots/01-browser-verified.png)
