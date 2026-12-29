# Day-18: Composable Components and Form Handling
**Concepts:** controlled/uncontrolled components, validation, forms

## Exercises
- **1.** RegistrationForm reusable component receives mode and onRegistered.
- **2.** Controlled form uses React state and onChange for all five fields.
- **3.** Uncontrolled form uses useRef and FormData to read values from the DOM.
- **4.** validate checks required fields, email format and 10-digit roll number.
- **5.** App shows successfully submitted details; invalid submissions are not appended.

## Run
Node 24.15+ LTS (or Node 22.22.2+) and npm. In this folder:
```sh
npm install
npm run dev
```
Open http://localhost:5118. To validate independently:
```sh
npm run build
npm test
```


## Expected screens and behavior
Register with valid name, 10-digit roll number, valid email, department and gender in either form. Empty and invalid values produce error text.

## Execution and screenshots
See `verification.txt` for the actual build/test output if present. The actual Chromium browser test output is saved in `browser-verification.txt`. Postman graphical UI screenshots, where required, remain pending; no such evidence is fabricated.

## Explain it in your own words
1. **What is a controlled input?** A form input with React state as its source of truth.
2. **What is an uncontrolled input?** An input whose current value is kept by the DOM.
3. **What does FormData do?** Reads named successful controls from the form element.
4. **Why prevent default submission?** To process data inside React without a page reload.
5. **Why is frontend validation insufficient for security?** A backend must validate any incoming data independently.

## Actual browser evidence
Generated directly from the tested running application using Chromium.

![01-browser-verified](screenshots/01-browser-verified.png)
