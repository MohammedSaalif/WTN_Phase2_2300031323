import React from 'react'
import { test, expect, afterEach } from 'vitest'
import { render, screen, fireEvent, cleanup, waitFor } from '@testing-library/react'
import App from './App.jsx'
afterEach(cleanup)
test('invalid required fields, email and roll are detected; controlled and uncontrolled submit', () => {
  render(<App />)
  fireEvent.click(screen.getByRole('button',{name:'Register Controlled'}))
  expect(screen.getAllByText('Required')).toHaveLength(5)
  const labels=['Student Name','Roll Number','Email','Department','Gender']
  const set=(idx, vals)=>labels.forEach((label,i)=>fireEvent.change(screen.getAllByLabelText(label)[idx],{target:{value:vals[i]}}))
  set(0,['Anu','abc','bad','CSE','Female']);fireEvent.click(screen.getByRole('button',{name:'Register Controlled'}))
  expect(screen.getByText('Enter a valid email')).toBeTruthy();expect(screen.getByText('Roll number must have 10 digits')).toBeTruthy()
  set(0,['Anu','2300031001','anu@example.edu','CSE','Female']);fireEvent.click(screen.getByRole('button',{name:'Register Controlled'}))
  expect(screen.getByRole('heading',{name:'Anu'})).toBeTruthy()
  set(1,['Ravi','2300031002','ravi@example.edu','IT','Male']);fireEvent.click(screen.getByRole('button',{name:'Register Uncontrolled'}))
  expect(screen.getByRole('heading',{name:'Ravi'})).toBeTruthy()
})
