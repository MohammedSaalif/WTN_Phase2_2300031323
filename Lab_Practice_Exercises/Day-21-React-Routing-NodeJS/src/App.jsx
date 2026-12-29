import React, { useEffect, useState } from 'react'
import { BrowserRouter, Routes, Route, NavLink, Link, Outlet, useParams } from 'react-router-dom'
import { students } from './students.js'
function StudentLayout() {
  return <section><h1>Students</h1><ul>{students.map(s => <li key={s.id}><Link to={String(s.id)}>{s.name}</Link></li>)}</ul><Outlet /></section>
}
function StudentDetails() {
  const { id } = useParams()
  const student = students.find(s => s.id === Number(id))
  return student ? <article><h2>{student.name}</h2><p>ID {student.id} • {student.department} • {student.marks}</p></article> : <p>Student not found.</p>
}
function NodeApi() {
  const [status,setStatus]=useState('Loading...')
  const [records,setRecords]=useState([])
  useEffect(()=>{
    let active=true
    fetch(import.meta.env.VITE_NODE_API_BASE || '/api/students').then(r=>{if(!r.ok) throw Error('HTTP '+r.status);return r.json()}).then(data=>{if(active){setRecords(data);setStatus('Node API responded')}}).catch(()=>{if(active)setStatus('Node server unavailable. Run npm run server.')})
    return ()=>{active=false}
  },[])
  return <section><h1>Node Server</h1><p role="status">{status}</p>{records.map(s=><p key={s.id}>{s.name} ({s.department})</p>)}</section>
}
export default function App() {
  return <BrowserRouter><nav><NavLink to="/">Home</NavLink><NavLink to="/students">Students</NavLink><NavLink to="/node">Node API</NavLink></nav><main>
    <Routes><Route path="/" element={<section><h1>Routing Transitions</h1><p>Explore nested routes or the real Node.js JSON API.</p></section>} />
      <Route path="/students" element={<StudentLayout />}><Route index element={<p>Choose a student to view details.</p>} /><Route path=":id" element={<StudentDetails />} /></Route>
      <Route path="/node" element={<NodeApi />} /><Route path="*" element={<h1>Page not found</h1>} />
    </Routes></main></BrowserRouter>
}
