import React from 'react'
import { test, expect, afterEach } from 'vitest'
import { render, screen, fireEvent, cleanup, waitFor } from '@testing-library/react'
import App from './App.jsx'
afterEach(cleanup)
test('nested dynamic route loads matching student', () => {
  window.history.replaceState({},'', '/students')
  render(<App />)
  expect(screen.getByText('Choose a student to view details.')).toBeTruthy()
  fireEvent.click(screen.getByRole('link',{name:'Mira Desai'}))
  expect(screen.getByRole('heading',{name:'Mira Desai'})).toBeTruthy()
  expect(screen.getByText('ID 103 • IT • 92')).toBeTruthy()
  fireEvent.click(screen.getByRole('link',{name:'Home'}))
  expect(screen.getByRole('heading',{name:'Routing Transitions'})).toBeTruthy()
})
test.runIf(process.env.DAY21_LIVE === '1')('Node API page reads real JSON response', async () => {
  window.history.replaceState({},'', '/node')
  render(<App />)
  expect(await screen.findByText('Node API responded')).toBeTruthy()
  expect(screen.getByText('Mira Desai (IT)')).toBeTruthy()
})
