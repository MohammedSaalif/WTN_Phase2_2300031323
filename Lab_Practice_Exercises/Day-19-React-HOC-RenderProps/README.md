# Day-19: Higher Order Components and Render Props
**Concepts:** HOC, render props, component reuse

## Exercises
- **1.** App.jsx defines withLogger, a function returning a component that logs lifecycle events.
- **2.** StudentList and CourseList are both wrapped; logs are shown and console cleanup runs on unmount.
- **3.** DataCounter uses a render function prop to pass count and increment to custom UI.
- **4.** The UI and README compare the plain, wrapped and render-prop approaches.

## Run
Node 24.15+ LTS (or Node 22.22.2+) and npm. In this folder:
```sh
npm install
npm run dev
```
Open http://localhost:5119. To validate independently:
```sh
npm run build
npm test
```


## Expected screens and behavior
See plain StudentList, logged StudentList/CourseList, and a render prop counter that increments.

## Execution and screenshots
See `verification.txt` for the actual build/test output if present. The actual Chromium browser test output is saved in `browser-verification.txt`. Postman graphical UI screenshots, where required, remain pending; no such evidence is fabricated.

## Explain it in your own words
1. **What does a HOC return?** A new component wrapping an existing component.
2. **Why use withLogger?** To add common logging without editing each list.
3. **What is a render prop?** A function passed into a component to decide what UI to render.
4. **Why compare normal components?** Normal components are simpler when no shared behavior is needed.
5. **Why does effect cleanup log unmount?** A returned cleanup runs when the wrapped instance is removed.

## Actual browser evidence
Generated directly from the tested running application using Chromium.

![01-browser-verified](screenshots/01-browser-verified.png)
