import React from 'react'
import { test, expect, afterEach } from 'vitest'
import { render, screen, fireEvent, cleanup, waitFor } from '@testing-library/react'
import App from './App.jsx'
afterEach(cleanup)
test('renders five reusable cards with details and layout', () => {
  render(<App />)
  expect(screen.getAllByRole('article')).toHaveLength(5)
  expect(screen.getByText('Mira Desai')).toBeTruthy()
  expect(screen.getByText('92')).toBeTruthy()
  expect(screen.getByText('WTN React Lab • Day 15')).toBeTruthy()
})
