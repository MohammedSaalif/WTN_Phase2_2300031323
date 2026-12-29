import React from 'react'
export function Header() { return <header><h1 style={{color:'white'}}>Student Directory</h1><p>Learning component composition</p></header> }
export function Footer() { return <footer>WTN React Lab • Day 15</footer> }
export function StudentDetails({ student }) {
  return <dl><dt>ID</dt><dd>{student.id}</dd><dt>Department</dt><dd>{student.department}</dd><dt>Marks</dt><dd>{student.marks}</dd></dl>
}
export function StudentCard({ student }) {
  return <article><h2>{student.name}</h2><StudentDetails student={student} /></article>
}
export function StudentList({ students }) {
  return <div className="grid">{students.map(student => <StudentCard key={student.id} student={student} />)}</div>
}
