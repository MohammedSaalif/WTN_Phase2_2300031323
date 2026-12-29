import React from 'react'
import { Header, Footer, StudentList } from './components.jsx'
import { students } from './students.js'
export default function App() { return <><Header /><main><StudentList students={students} /></main><Footer /></> }
