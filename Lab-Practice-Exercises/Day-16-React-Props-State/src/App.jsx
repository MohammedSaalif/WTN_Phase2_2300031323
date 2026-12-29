import React, { useState } from 'react'
import { students } from './students.js'
export function StudentCard({ id, name, department, marks }) {
  return <article><h3>{name}</h3><p>ID {id} • {department}</p><p>Marks: {marks}</p></article>
}
function Counter() {
  const [count, setCount] = useState(0)
  return <section><h2>Counter</h2><p>Count: {count}</p><button onClick={() => setCount(c => c + 1)}>Increment</button><button onClick={() => setCount(c => c - 1)}>Decrement</button><button onClick={() => setCount(0)}>Reset</button></section>
}
function MarksCalculator() {
  const [marks, setMarks] = useState(['', '', ''])
  const valid = marks.every(mark => mark.trim() !== '' && Number.isFinite(Number(mark)) && Number(mark) >= 0 && Number(mark) <= 100)
  const total = valid ? marks.reduce((sum, mark) => sum + Number(mark), 0) : 0
  const pass = valid && marks.every(mark => Number(mark) >= 35)
  return <section><h2>Marks Calculator</h2>{marks.map((mark, index) => <label key={index}>Subject {index + 1}<input type="number" min="0" max="100" value={mark} onChange={e => setMarks(old => old.map((value, i) => i === index ? e.target.value : value))} /></label>)}
    {valid ? <><p>Total: {total}</p><p>Average: {(total / 3).toFixed(2)}</p><p>Result: {pass ? 'Pass' : 'Fail'}</p></> : <p>Enter marks from 0 to 100 for all subjects.</p>}
  </section>
}
export default function App() {
  const [query, setQuery] = useState('')
  const filtered = students.filter(s => [s.id, s.name, s.department].some(v => String(v).toLowerCase().includes(query.toLowerCase())))
  return <main><h1>Student Props and State</h1><Counter /><MarksCalculator /><section><h2>Student Search</h2><label>Search students<input value={query} onChange={e => setQuery(e.target.value)} placeholder="Name, ID or department" /></label>
    <div className="grid">{filtered.map(s => <StudentCard key={s.id} {...s} />)}</div>
    {!filtered.length && <p>No students match.</p>}
  </section></main>
}
