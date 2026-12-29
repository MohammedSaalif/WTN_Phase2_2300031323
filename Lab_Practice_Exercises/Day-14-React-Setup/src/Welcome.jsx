import React from 'react'
export default function Welcome({ student }) {
  return <section><h2>Welcome, {student.name}!</h2>
    <p>Roll number: {student.rollNumber}</p><p>Department: {student.department}</p><p>Programme: {student.programme}</p>
  </section>
}
