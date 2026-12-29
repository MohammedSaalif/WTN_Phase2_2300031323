import React from 'react'
import { test, expect, afterEach } from 'vitest'
import { render, screen, fireEvent, cleanup, waitFor } from '@testing-library/react'
import App from './App.jsx'
afterEach(cleanup)
test('events, refs and both lifecycle demos work', () => {
  render(<App />)
  expect(screen.getByText('Class mounted')).toBeTruthy()
  expect(screen.getByText('Effect mounted')).toBeTruthy()
  const input = screen.getByLabelText('Name')
  fireEvent.change(input,{target:{value:'Anu'}})
  fireEvent.click(screen.getByRole('button',{name:'Focus input'}))
  expect(document.activeElement).toBe(input)
  fireEvent.click(screen.getByRole('button',{name:'Read input'}))
  expect(screen.getByText('Read value: Anu')).toBeTruthy()
  fireEvent.click(screen.getByRole('button',{name:'Submit'}))
  expect(screen.getByText('Submitted: Anu')).toBeTruthy()
  fireEvent.click(screen.getByRole('button',{name:'Highlight DOM element'}))
  expect(screen.getByText('Ref target').style.backgroundColor).toBe('lightgoldenrodyellow')
  fireEvent.click(screen.getByRole('button',{name:'Update value'}))
  expect(screen.getByText('Class updated: 1')).toBeTruthy()
  expect(screen.getByText('Effect updated: 1')).toBeTruthy()
  fireEvent.click(screen.getByRole('button',{name:'Unmount'}))
  expect(screen.getByText('Class unmounted')).toBeTruthy()
  expect(screen.getByText('Effect unmounted')).toBeTruthy()
})
