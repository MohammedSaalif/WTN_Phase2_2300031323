import React from 'react'
import { test, expect, afterEach } from 'vitest'
import { render, screen, fireEvent, cleanup, waitFor } from '@testing-library/react'
import App from './App.jsx'
afterEach(cleanup)
test('counter, calculator and search respond to input', () => {
  render(<App />)
  fireEvent.click(screen.getByRole('button', {name:'Increment'}))
  expect(screen.getByText('Count: 1')).toBeTruthy()
  for (let i=1;i<=3;i++) fireEvent.change(screen.getByLabelText('Subject '+i), {target:{value:String(50+i*10)}})
  expect(screen.getByText('Total: 210')).toBeTruthy()
  expect(screen.getByText('Average: 70.00')).toBeTruthy()
  expect(screen.getByText('Result: Pass')).toBeTruthy()
  fireEvent.change(screen.getByLabelText('Subject 1'), {target:{value:'20'}})
  expect(screen.getByText('Result: Fail')).toBeTruthy()
  fireEvent.change(screen.getByLabelText('Search students'), {target:{value:'Mira'}})
  expect(screen.getAllByRole('article')).toHaveLength(1)
})
