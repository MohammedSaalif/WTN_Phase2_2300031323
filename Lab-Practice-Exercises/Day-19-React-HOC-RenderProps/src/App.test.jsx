import React from 'react'
import { test, expect, afterEach } from 'vitest'
import { render, screen, fireEvent, cleanup, waitFor } from '@testing-library/react'
import App from './App.jsx'
afterEach(cleanup)
test('logged wrapped components and render prop state are visible', () => {
  render(<App />)
  expect(screen.getByText('StudentList mounted')).toBeTruthy()
  expect(screen.getByText('CourseList mounted')).toBeTruthy()
  fireEvent.click(screen.getByRole('button',{name:'Increase'}))
  expect(screen.getByText('Render prop count: 1')).toBeTruthy()
  fireEvent.click(screen.getByRole('button',{name:'Unmount logged lists'}))
  expect(screen.queryByText('Wrapped Students')).toBeFalsy()
})
