import React from 'react'
import { test, expect, afterEach } from 'vitest'
import { render, screen, fireEvent, cleanup, waitFor } from '@testing-library/react'
import App from './App.jsx'
afterEach(cleanup)
test('shows the student information', () => {
  render(<App />)
  expect(screen.getByText('Welcome, Mohammed Saalif Udyawar!')).toBeTruthy()
  expect(screen.getByText('Roll number: 2300031323')).toBeTruthy()
})
