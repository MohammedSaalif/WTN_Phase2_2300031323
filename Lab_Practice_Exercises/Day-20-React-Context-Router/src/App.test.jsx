import React from 'react'
import { test, expect, afterEach } from 'vitest'
import { render, screen, fireEvent, cleanup, waitFor } from '@testing-library/react'
import App from './App.jsx'
afterEach(cleanup)
test('public navigation and protected route require login', async () => {
  window.history.replaceState({},'', '/')
  render(<App />)
  fireEvent.click(screen.getByRole('link',{name:'Courses'}))
  expect(screen.getByRole('heading',{name:'Courses'})).toBeTruthy()
  fireEvent.click(screen.getByRole('link',{name:'Dashboard'}))
  expect(await screen.findByRole('heading',{name:'Login'})).toBeTruthy()
  fireEvent.change(screen.getByLabelText('Demo name'),{target:{value:'Saalif'}})
  fireEvent.click(screen.getByRole('button',{name:'Sign in'}))
  expect(await screen.findByRole('heading',{name:'Student Dashboard'})).toBeTruthy()
  fireEvent.click(screen.getByRole('button',{name:'Log out'}))
  expect(await screen.findByRole('heading',{name:'Login'})).toBeTruthy()
})
