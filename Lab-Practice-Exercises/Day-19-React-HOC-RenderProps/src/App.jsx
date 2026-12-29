import React, { useEffect, useState } from 'react'
import { students } from './students.js'
const courses = ['Java', 'React', 'MySQL']
export function withLogger(Wrapped) {
  function Logged(props) {
    useEffect(() => {
      const name = Wrapped.displayName || Wrapped.name
      console.log(name + ' mounted')
      props.onLog?.(name + ' mounted')
      return () => console.log(name + ' unmounted')
    }, [props.onLog])
    return <Wrapped {...props} />
  }
  Logged.displayName = 'withLogger(' + (Wrapped.displayName || Wrapped.name) + ')'
  return Logged
}
export function StudentList() { return <ul>{students.map(s => <li key={s.id}>{s.name}</li>)}</ul> }
export function CourseList() { return <ul>{courses.map(c => <li key={c}>{c}</li>)}</ul> }
StudentList.displayName = "StudentList"
CourseList.displayName = "CourseList"
const LoggedStudentList = withLogger(StudentList)
const LoggedCourseList = withLogger(CourseList)
export function DataCounter({ render }) {
  const [count, setCount] = useState(0)
  return render(count, () => setCount(n => n+1))
}
export default function App() {
  const [log, setLog] = useState([])
  const addLog = React.useCallback(message => setLog(old => [...old, message]), [])
  const [showLogged,setShowLogged] = useState(true)
  return <main><h1>HOC and Render Props</h1>
    <section><h2>Normal component</h2><StudentList /></section>
    <section><h2>Higher Order Components</h2><button onClick={() => setShowLogged(v => !v)}>{showLogged?'Unmount logged lists':'Mount logged lists'}</button>
      {showLogged && <><h3>Wrapped Students</h3><LoggedStudentList onLog={addLog} /><h3>Wrapped Courses</h3><LoggedCourseList onLog={addLog} /></>}
      <p>Logger records:</p><ul>{log.map((line,i) => <li key={i}>{line}</li>)}</ul>
    </section><section><h2>Render Props</h2><DataCounter render={(count, increment) => <><p>Render prop count: {count}</p><button onClick={increment}>Increase</button></>} /></section>
    <section><h2>Comparison</h2><ul><li>Normal: directly renders its own content.</li><li>Higher Order Component: wraps another component to add behavior.</li><li>Render props: gives state and actions to a function deciding the UI.</li></ul></section>
  </main>
}
