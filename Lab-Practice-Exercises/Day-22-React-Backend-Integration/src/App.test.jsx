import React from 'react'
import { test, expect, afterEach } from 'vitest'
import { render, screen, fireEvent, cleanup, waitFor, within } from '@testing-library/react'
import App, {validateStudent} from './App.jsx'
afterEach(cleanup)
test('validates required fields, email and marks',()=>{
  expect(validateStudent({studentName:'',email:'',department:'',marks:''})).toBe('Please fill every field.')
  expect(validateStudent({studentName:'Riya',email:'invalid',department:'CSE',marks:50})).toBe('Enter a valid email.')
  expect(validateStudent({studentName:'Riya',email:'r@example.edu',department:'CSE',marks:101})).toBe('Marks must be between 0 and 100.')
  expect(validateStudent({studentName:'Riya',email:'r@example.edu',department:'CSE',marks:50})).toBe('')
})
test.runIf(process.env.DAY22_LIVE === '1')('real API: React registers, searches, updates and deletes', async ()=>{
  render(<App />)
  await waitFor(()=>expect(screen.getAllByRole('row').length).toBeGreaterThan(1),{timeout:30000})
  const set=(label,value)=>fireEvent.change(screen.getByLabelText(label),{target:{value}})
  const unique='Frontend test '+Date.now()
  set('Student Name',unique);set('Department','CSE');set('Email','ui-test@example.edu');set('Marks','78')
  fireEvent.click(screen.getByRole('button',{name:'Register Student'}))
  await screen.findByText(unique, {}, {timeout:30000})
  set('Search students',unique)
  expect(screen.getAllByRole('row')).toHaveLength(2)
  const editButton=within(screen.getByText(unique).closest('tr')).getByRole('button',{name:'Edit'})
  await waitFor(()=>expect(editButton.disabled).toBe(false),{timeout:30000})
  fireEvent.click(editButton)
  set('Marks','91')
  fireEvent.click(screen.getByRole('button',{name:'Save Changes'}))
  await screen.findByText('91', {}, {timeout:30000})
  const deleteButton=within(screen.getByText(unique).closest('tr')).getByRole('button',{name:'Delete'})
  await waitFor(()=>expect(deleteButton.disabled).toBe(false),{timeout:30000})
  fireEvent.click(deleteButton)
  await screen.findByText('No students found.', {}, {timeout:30000})
  expect(screen.queryByText(unique)).toBeFalsy()
},120000)
