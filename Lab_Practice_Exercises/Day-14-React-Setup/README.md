# Day-14: Introduction to React and Project Setup
**Concepts:** Vite, React, JSX, reusable components

## Exercises
- **1.** Check Node and npm with `node -v` and `npm -v`.
- **2.** Create a Vite React project in this folder. Vite replaces deprecated Create React App for this practical.
- **3.** `package.json` declares dependencies and commands; `src/` stores source; `public/` stores files served unchanged; `App.jsx` defines the page; `main.jsx` mounts React in the root element.
- **4.** `src/Welcome.jsx` accepts and displays student information.

## Run
Node 24.15+ LTS (or Node 22.22.2+) and npm. In this folder:
```sh
npm install
npm run dev
```
Open http://localhost:5114. To validate independently:
```sh
npm run build
npm test
```


## Expected screens and behavior
Student React App with the welcome name, roll number, department and programme.

## Execution and screenshots
See `verification.txt` for the actual build/test output if present. The actual Chromium browser test output is saved in `browser-verification.txt`. Postman graphical UI screenshots, where required, remain pending; no such evidence is fabricated.

## Explain it in your own words
1. **What is React?** A library for building interfaces with components.
2. **What is JSX?** Syntax that describes UI inside JavaScript.
3. **Why Vite?** It provides fast development and production builds.
4. **What does createRoot do?** It mounts a React component tree in a DOM node.
5. **What is a prop?** Input passed from a parent component.

## Actual browser evidence
Generated directly from the tested running application using Chromium.

![01-browser-verified](screenshots/01-browser-verified.png)
