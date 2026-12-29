# Day-20: Context API and React Router
**Concepts:** React Router, createContext, useContext, route guard

## Exercises
- **1.** AppRoutes defines Home, Student, Courses, About and a Student Dashboard.
- **2.** Navigation uses NavLink for client-side route transitions.
- **3.** AuthProvider supplies shared auth state with Context API.
- **4.** Login locally sets a demo user and logout clears it. This is a frontend exercise, not production authentication.
- **5.** ProtectedRoute redirects unauthorized dashboard visitors to /login and returns after login.

## Run
Node 24.15+ LTS (or Node 22.22.2+) and npm. In this folder:
```sh
npm install
npm run dev
```
Open http://localhost:5120. To validate independently:
```sh
npm run build
npm test
```


## Expected screens and behavior
Home, /student, /courses, /about; /student/dashboard redirects to /login until a demo name is submitted; logout protects the dashboard again.

## Execution and screenshots
See `verification.txt` for the actual build/test output if present. The actual Chromium browser test output is saved in `browser-verification.txt`. Postman graphical UI screenshots, where required, remain pending; no such evidence is fabricated.

## Explain it in your own words
1. **What is client-side routing?** Switching UI based on URL without full page requests.
2. **What is Context API?** A way to supply shared values to descendants.
3. **What does useContext do?** Reads the nearest provider value.
4. **What does Navigate do?** Changes the current route declaratively.
5. **Does a client route guard secure a backend?** No. The backend must enforce its own authentication and authorization.

## Actual browser evidence
Generated directly from the tested running application using Chromium.

![01-browser-verified](screenshots/01-browser-verified.png)
