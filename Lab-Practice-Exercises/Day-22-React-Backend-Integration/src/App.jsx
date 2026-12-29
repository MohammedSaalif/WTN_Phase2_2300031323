import React, { useEffect, useState } from 'react'
const API = import.meta.env.VITE_API_BASE || '/api/students'
const initial = {studentName:'',department:'',email:'',marks:''}
const departments = ['CSE','ECE','IT','MECH','CIVIL']
export function validateStudent(form) {
  if (!form.studentName.trim() || !form.department || !form.email.trim() || String(form.marks).trim() === '') return 'Please fill every field.'
  if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.email)) return 'Enter a valid email.'
  if (!Number.isFinite(Number(form.marks)) || Number(form.marks) < 0 || Number(form.marks) > 100) return 'Marks must be between 0 and 100.'
  return ''
}
async function apiRequest(path='', options={}) {
  const response = await fetch(API + path, options)
  const data = await response.json().catch(()=>null)
  if (!response.ok) throw new Error(data?.message || 'Request failed: HTTP ' + response.status)
  return data
}
export default function App() {
  const [students,setStudents]=useState([])
  const [form,setForm]=useState({...initial})
  const [editing,setEditing]=useState(null)
  const [query,setQuery]=useState('')
  const [loading,setLoading]=useState(false)
  const [busy,setBusy]=useState(false)
  const [error,setError]=useState('')
  const [message,setMessage]=useState('')
  async function refresh() {
    setLoading(true)
    try { setStudents(await apiRequest()) }
    catch (err) { setError(err.message || 'Could not load students') }
    finally { setLoading(false) }
  }
  useEffect(()=>{refresh()},[])
  function field(e) { setForm(old=>({...old,[e.target.name]:e.target.value})) }
  function reset() { setForm({...initial}); setEditing(null) }
  async function submit(e) {
    e.preventDefault();setError('');setMessage('')
    const invalid=validateStudent(form);if(invalid){setError(invalid);return}
    setBusy(true)
    try {
      await apiRequest(editing===null?'':'/'+editing,{method:editing===null?'POST':'PUT',headers:{'Content-Type':'application/json'},body:JSON.stringify({...form,studentName:form.studentName.trim(),email:form.email.trim(),marks:Number(form.marks)})})
      setMessage(editing===null?'Student registered':'Student updated');reset();await refresh()
    } catch(err){setError(err.message)} finally{setBusy(false)}
  }
  function edit(student) { setEditing(student.studentId);setForm({studentName:student.studentName,department:student.department,email:student.email,marks:String(student.marks)});setError('');setMessage('') }
  async function remove(id) {
    setBusy(true);setError('');setMessage('')
    try {await apiRequest('/'+id,{method:'DELETE'});setMessage('Student deleted');if(editing===id)reset();await refresh()}
    catch(err){setError(err.message)}finally{setBusy(false)}
  }
  const filtered=students.filter(student=>[student.studentId,student.studentName,student.department,student.email].some(value=>String(value).toLowerCase().includes(query.toLowerCase().trim())))
  return <main><h1>Student Management System</h1><p>React frontend connected to Spring Boot REST API</p>
    {error && <p className="error" role="alert">{error}</p>}{message && <p className="success" role="status">{message}</p>}
    <section><h2>{editing===null?'Student Registration':'Update Student '+editing}</h2><form noValidate onSubmit={submit}>
      <label>Student Name<input name="studentName" value={form.studentName} onChange={field} required /></label>
      <label>Department<select aria-label="Department" name="department" value={form.department} onChange={field} required><option value="">Select</option>{departments.map(d=><option key={d}>{d}</option>)}</select></label>
      <label>Email<input name="email" type="email" value={form.email} onChange={field} required /></label>
      <label>Marks<input name="marks" type="number" min="0" max="100" value={form.marks} onChange={field} required /></label>
      <button disabled={busy}>{editing===null?'Register Student':'Save Changes'}</button>{editing!==null&&<button type="button" onClick={reset}>Cancel</button>}
    </form></section>
    <section><h2>Student List</h2><label>Search students<input value={query} onChange={e=>setQuery(e.target.value)} placeholder="Name, ID, department or email" /></label>
      <button disabled={loading||busy} onClick={()=>{setError('');refresh()}}>Refresh</button>
      {loading?<p role="status">Loading students...</p>:<div className="table-scroll"><table><thead><tr><th>ID</th><th>Name</th><th>Department</th><th>Email</th><th>Marks</th><th>Actions</th></tr></thead>
      <tbody>{filtered.map(s=><tr key={s.studentId}><td>{s.studentId}</td><td>{s.studentName}</td><td>{s.department}</td><td>{s.email}</td><td>{s.marks}</td><td><button disabled={busy} onClick={()=>edit(s)}>Edit</button><button className="danger" disabled={busy} onClick={()=>remove(s.studentId)}>Delete</button></td></tr>)}</tbody></table></div>}
      {!loading&&!filtered.length&&<p>No students found.</p>}
    </section></main>
}
