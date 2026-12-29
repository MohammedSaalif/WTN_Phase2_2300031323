# Day-17: React Events, Refs and Lifecycle
**Concepts:** events, refs, class lifecycle, effects

## Exercises
- **1.** Event handlers use onClick, onChange and onSubmit in App.jsx.
- **2.** useRef focuses and reads the input; a separate ref accesses and highlights a paragraph DOM node.
- **3.** ClassLifecycle defines componentDidMount, componentDidUpdate and componentWillUnmount.
- **4.** HookLifecycle uses effects and cleanup to log equivalent mount/update/unmount events; controls trigger each event.

## Run
Node 24.15+ LTS (or Node 22.22.2+) and npm. In this folder:
```sh
npm install
npm run dev
```
Open http://localhost:5117. To validate independently:
```sh
npm run build
npm test
```


## Expected screens and behavior
Enter a name, click Focus input, Read input, Submit and Highlight DOM element. Update value and Unmount show the two lifecycle logs.

## Execution and screenshots
See `verification.txt` for the actual build/test output if present. The actual Chromium browser test output is saved in `browser-verification.txt`. Postman graphical UI screenshots, where required, remain pending; no such evidence is fabricated.

## Explain it in your own words
1. **What is an event handler?** A function reacting to a user event.
2. **Why preventDefault?** To stop a form from reloading the document.
3. **What is useRef?** A mutable reference that persists across renders.
4. **When does componentWillUnmount run?** Before a class component is removed.
5. **How does useEffect clean up?** Return a cleanup function from its callback.

## Actual browser evidence
Generated directly from the tested running application using Chromium.

![01-browser-verified](screenshots/01-browser-verified.png)
