import React, { useRef, useState } from 'react'
const empty = {name:'',roll:'',email:'',department:'',gender:''}
export function validate(values) {
  const errors = {}
  for (const [key, value] of Object.entries(values)) if (!String(value).trim()) errors[key] = 'Required'
  if (values.email && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(values.email)) errors.email='Enter a valid email'
  if (values.roll && !/^\d{10}$/.test(values.roll)) errors.roll='Roll number must have 10 digits'
  return errors
}
export function RegistrationForm({ mode, onRegistered }) {
  const controlled = mode === 'Controlled'
  const [values, setValues] = useState(empty)
  const [errors, setErrors] = useState({})
  const form = useRef(null)
  const props = key => controlled ? { value: values[key], onChange: e => setValues(old => ({...old,[key]: e.target.value})) } : { defaultValue: '' }
  function submit(e) {
    e.preventDefault()
    const data = controlled ? values : Object.fromEntries(new FormData(form.current))
    const clean = Object.fromEntries(Object.entries(data).map(([k,v]) => [k,String(v).trim()]))
    const next = validate(clean); setErrors(next)
    if (!Object.keys(next).length) { onRegistered({ ...clean, mode }); if (controlled) setValues({...empty}); else form.current.reset() }
  }
  return <section><h2>{mode} Student Registration</h2><form ref={form} onSubmit={submit} noValidate>
    <label>Student Name<input name="name" {...props('name')} /></label><p className="error">{errors.name}</p>
    <label>Roll Number<input name="roll" {...props('roll')} /></label><p className="error">{errors.roll}</p>
    <label>Email<input name="email" type="email" {...props('email')} /></label><p className="error">{errors.email}</p>
    <label>Department<select aria-label="Department" name="department" {...props('department')}><option value="">Choose</option>{['CSE','ECE','IT','MECH','CIVIL'].map(d => <option key={d}>{d}</option>)}</select></label><p className="error">{errors.department}</p>
    <label>Gender<select aria-label="Gender" name="gender" {...props('gender')}><option value="">Choose</option>{['Female','Male','Other','Prefer not to say'].map(g => <option key={g}>{g}</option>)}</select></label><p className="error">{errors.gender}</p>
    <button>Register {mode}</button>
  </form></section>
}
export default function App() {
  const [registered, setRegistered] = useState([])
  return <main><h1>Student Registration Forms</h1><div className="grid">
    <RegistrationForm mode="Controlled" onRegistered={student => setRegistered(old => [...old,student])} />
    <RegistrationForm mode="Uncontrolled" onRegistered={student => setRegistered(old => [...old,student])} />
  </div><section><h2>Submitted Students</h2>{registered.length ? registered.map((student,i) => <article key={i}><h3>{student.name}</h3><p>{student.roll} • {student.email}</p><p>{student.department} • {student.gender} • {student.mode}</p></article>) : <p>No registrations yet.</p>}</section></main>
}
