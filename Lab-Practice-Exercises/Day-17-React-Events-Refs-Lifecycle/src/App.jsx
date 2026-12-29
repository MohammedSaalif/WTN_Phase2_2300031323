import React, { Component, useEffect, useRef, useState } from 'react'
export class ClassLifecycle extends Component {
  componentDidMount() { this.props.record('Class mounted') }
  componentDidUpdate(old) { if (old.value !== this.props.value) this.props.record('Class updated: ' + this.props.value) }
  componentWillUnmount() { this.props.record('Class unmounted') }
  render() { return <p>Class component value: {this.props.value}</p> }
}
function HookLifecycle({ value, record }) {
  const first = useRef(true)
  useEffect(() => { record('Effect mounted'); return () => record('Effect unmounted') }, [record])
  useEffect(() => {
    if (first.current) first.current = false
    else record('Effect updated: ' + value)
  }, [value, record])
  return <p>Function component value: {value}</p>
}
export default function App() {
  const [name, setName] = useState('')
  const [submitted, setSubmitted] = useState('')
  const [read, setRead] = useState('')
  const [visible, setVisible] = useState(true)
  const [value, setValue] = useState(0)
  const [log, setLog] = useState([])
  const record = React.useCallback(message => setLog(old => [...old, message]), [])
  const input = useRef(null)
  const highlight = useRef(null)
  function submit(event) { event.preventDefault(); setSubmitted(name.trim()); record('Form submitted') }
  return <main><h1>Events, Refs and Lifecycle</h1>
    <section><h2>Event handlers and refs</h2><form onSubmit={submit}><label>Name<input ref={input} value={name} onChange={e => setName(e.target.value)} required /></label><button type="submit">Submit</button></form>
      <button onClick={() => input.current.focus()}>Focus input</button>
      <button onClick={() => setRead(input.current.value)}>Read input</button>
      <button onClick={() => { highlight.current.style.backgroundColor = 'lightgoldenrodyellow' }}>Highlight DOM element</button>
      <p ref={highlight}>Ref target</p><p>Read value: {read}</p><p>Submitted: {submitted}</p>
    </section><section><h2>Lifecycle demo</h2><button onClick={() => setValue(v => v + 1)}>Update value</button><button onClick={() => setVisible(v => !v)}>{visible ? 'Unmount' : 'Mount'}</button>
      {visible && <><ClassLifecycle value={value} record={record} /><HookLifecycle value={value} record={record} /></>}
      <ul>{log.map((line, i) => <li key={i}>{line}</li>)}</ul>
    </section></main>
}
