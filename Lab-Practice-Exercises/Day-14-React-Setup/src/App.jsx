import React from 'react'
import Welcome from './Welcome.jsx'
const student = { name: 'Mohammed Saalif Udyawar', rollNumber: '2300031323', department: 'Computer Science', programme: 'Wipro TalentNext' }
export default function App() {
  return <main><h1>Student React App</h1><Welcome student={student} /></main>
}
