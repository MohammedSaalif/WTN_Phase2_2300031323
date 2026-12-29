import React, { createContext, useContext, useState } from 'react'
import { BrowserRouter, Routes, Route, NavLink, Navigate, useLocation } from 'react-router-dom'
import { students } from './students.js'
export const AuthContext = createContext(null)
export function AuthProvider({ children }) {
  const [user, setUser] = useState(null)
  return <AuthContext.Provider value={{ user, login: name => setUser(name), logout: () => setUser(null) }}>{children}</AuthContext.Provider>
}
function Navigation() {
  const { user, logout } = useContext(AuthContext)
  return <nav><NavLink to="/">Home</NavLink><NavLink to="/student">Student</NavLink><NavLink to="/courses">Courses</NavLink><NavLink to="/about">About</NavLink><NavLink to="/student/dashboard">Dashboard</NavLink>
    {user ? <><span>Signed in as {user}</span><button onClick={logout}>Log out</button></> : <NavLink to="/login">Login</NavLink>}
  </nav>
}
export function ProtectedRoute({ children }) {
  const { user } = useContext(AuthContext)
  const location = useLocation()
  return user ? children : <Navigate to="/login" replace state={{from: location.pathname}} />
}
function Login() {
  const [name,setName]=useState('')
  const {user,login}=useContext(AuthContext)
  const location=useLocation()
  if (user) return <Navigate to={location.state?.from || '/student/dashboard'} replace />
  return <section><h1>Login</h1><p>Local demonstration authentication; no real account/password is stored.</p><form onSubmit={e=>{e.preventDefault(); if(name.trim()) login(name.trim())}}><label>Demo name<input required value={name} onChange={e=>setName(e.target.value)} /></label><button>Sign in</button></form></section>
}
function Dashboard() { const {user}=useContext(AuthContext); return <section><h1>Student Dashboard</h1><p>Welcome {user}. This page requires demo authentication.</p></section> }
export function AppRoutes() {
  return <><Navigation /><main><Routes>
    <Route path="/" element={<section><h1>Home</h1><p>Student Management portal</p></section>} />
    <Route path="/student" element={<section><h1>Student</h1><ul>{students.map(s=><li key={s.id}>{s.name}</li>)}</ul></section>} />
    <Route path="/courses" element={<section><h1>Courses</h1><p>Java, Spring and React</p></section>} />
    <Route path="/about" element={<section><h1>About</h1><p>WTN practical Day 20</p></section>} />
    <Route path="/student/dashboard" element={<ProtectedRoute><Dashboard /></ProtectedRoute>} />
    <Route path="/login" element={<Login />} />
    <Route path="*" element={<section><h1>Page not found</h1><NavLink to="/">Return Home</NavLink></section>} />
  </Routes></main></>
}
export default function App() { return <BrowserRouter><AuthProvider><AppRoutes /></AuthProvider></BrowserRouter> }
