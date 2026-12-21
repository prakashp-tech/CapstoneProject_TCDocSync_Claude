import { cleanup, render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { afterEach, describe, expect, it } from 'vitest'
import App from './App'

const MOCK_TEXT = 'Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!'
const OLD_TEXT = 'Valid user - Please Proceed to Login. Greetings!!!'

afterEach(() => {
  cleanup()
})

async function login(user: ReturnType<typeof userEvent.setup>, username: string, password: string) {
  const u = screen.getByLabelText('Username')
  const p = screen.getByLabelText('Password')
  await user.clear(u)
  await user.clear(p)
  if (username) await user.type(u, username)
  if (password) await user.type(p, password)
  await user.click(screen.getByRole('button', { name: 'Login' }))
}

describe('SCRUM-44 mock login success message', () => {
  it('AC-1 / AC-1.4: mock pair shows the new message in the status element', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'demo@example.test', 'DemoPass123!')
    expect(screen.getByRole('status').textContent).toBe(MOCK_TEXT)
  })

  it('AC-1.1: text is exact and uses three ASCII periods (no U+2026)', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'demo@example.test', 'DemoPass123!')
    const text = screen.getByRole('status').textContent ?? ''
    expect(text).toBe(MOCK_TEXT)
    expect(text).not.toContain('…')
  })

  it('AC-1.2: message is visible after clicking Login', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'demo@example.test', 'DemoPass123!')
    // jest-dom is not installed, so check visibility with plain DOM APIs.
    const status = screen.getByRole('status')
    expect(document.body.contains(status)).toBe(true)
    expect(status.hasAttribute('hidden')).toBe(false)
    const style = window.getComputedStyle(status)
    expect(style.display).not.toBe('none')
    expect(style.visibility).not.toBe('hidden')
  })

  it('AC-1.3: no message on initial render or before clicking Login', async () => {
    const user = userEvent.setup()
    render(<App />)
    expect(screen.queryByRole('status')).toBeNull()
    await user.type(screen.getByLabelText('Username'), 'demo@example.test')
    await user.type(screen.getByLabelText('Password'), 'DemoPass123!')
    expect(screen.queryByRole('status')).toBeNull()
  })

  it('AC-1.5: status element is the next sibling of the Login button in the form', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'demo@example.test', 'DemoPass123!')
    const button = screen.getByRole('button', { name: 'Login' })
    const status = screen.getByRole('status')
    expect(button.closest('form')!.contains(status)).toBe(true)
    expect(button.nextElementSibling).toBe(status)
  })

  it('AC-1.6: exactly one status; mock login replaces an earlier user@123 message', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'demo@example.test', 'DemoPass123!')
    expect(screen.getAllByRole('status')).toHaveLength(1)
    await login(user, 'user@123', '12345')
    expect(screen.getByRole('status').textContent).toBe(OLD_TEXT)
    await login(user, 'demo@example.test', 'DemoPass123!')
    expect(screen.getAllByRole('status')).toHaveLength(1)
    expect(screen.getByRole('status').textContent).toBe(MOCK_TEXT)
    expect(screen.queryByText(OLD_TEXT, { exact: true })).toBeNull()
  })

  it('AC-1.7: message persists and the URL does not change', async () => {
    const user = userEvent.setup()
    const before = window.location.href
    render(<App />)
    await login(user, 'demo@example.test', 'DemoPass123!')
    expect(screen.getByRole('status').textContent).toBe(MOCK_TEXT)
    expect(window.location.href).toBe(before)
  })

  it('AC-2: existing user@123 / 12345 pair still shows the old message', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'user@123', '12345')
    expect(screen.getByRole('status').textContent).toBe(OLD_TEXT)
  })

  it.each([
    ['empty fields', '', ''],
    ['mock username, wrong password', 'demo@example.test', 'wrong'],
    ['wrong username, mock password', 'other@example.test', 'DemoPass123!'],
    ['username case variant', 'Demo@example.test', 'DemoPass123!'],
    ['username trailing space', 'demo@example.test ', 'DemoPass123!'],
    ['password case variant', 'demo@example.test', 'demopass123!'],
    ['password trailing space', 'demo@example.test', 'DemoPass123! '],
    ['user@123 with wrong password', 'user@123', 'nope'],
  ])('AC-3: %s shows no message', async (_label, username, password) => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, username, password)
    expect(screen.queryByRole('status')).toBeNull()
  })
})
