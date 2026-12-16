import { act, cleanup, render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { afterEach, describe, expect, it, vi } from 'vitest'
import App from './App'

const NEW_TEXT = 'Valid user - Please Proceed to Login. Greetings!!!'
const OLD_TEXT = 'Valid user - Please Proceed to Login'

afterEach(() => {
  vi.useRealTimers()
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

describe('SCRUM-42 login success message', () => {
  it('AC-1: shows the exact new message for user@123 / 12345', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'user@123', '12345')
    expect(screen.getAllByRole('status')).toHaveLength(1)
    expect(screen.getByRole('status').textContent).toBe(NEW_TEXT)
  })

  it('AC-2: message persists with no action (fake timers) and after field edits', async () => {
    vi.useFakeTimers({ shouldAdvanceTime: true })
    const user = userEvent.setup({ advanceTimers: vi.advanceTimersByTime })
    render(<App />)
    await login(user, 'user@123', '12345')
    await act(async () => {
      vi.advanceTimersByTime(60000)
    })
    expect(screen.getByRole('status').textContent).toBe(NEW_TEXT)
    await user.type(screen.getByLabelText('Username'), 'x')
    expect(screen.getByRole('status').textContent).toBe(NEW_TEXT)
  })

  it('AC-3: old standalone message is not displayed (exact match)', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'user@123', '12345')
    expect(screen.queryByText(OLD_TEXT, { exact: true })).toBeNull()
    expect(screen.getByText(NEW_TEXT, { exact: true })).toBeTruthy()
  })

  it('AC-4: message follows the Login button inside the form (DOM order)', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'user@123', '12345')
    const button = screen.getByRole('button', { name: 'Login' })
    const status = screen.getByRole('status')
    const form = button.closest('form')
    expect(form).not.toBeNull()
    expect(form!.contains(status)).toBe(true)
    expect(button.compareDocumentPosition(status) & Node.DOCUMENT_POSITION_FOLLOWING).toBeTruthy()
  })

  it.each([
    ['wrong username', 'other', '12345'],
    ['wrong password', 'user@123', 'nope'],
    ['both wrong', 'other', 'nope'],
    ['empty fields', '', ''],
    ['old pair', 'capstone_test_user', 'DemoOnly-7x!42'],
    ['username case variant', 'USER@123', '12345'],
    ['username leading space', ' user@123', '12345'],
    ['username trailing space', 'user@123 ', '12345'],
    ['password trailing space', 'user@123', '12345 '],
  ])('AC-5: %s shows no message', async (_label, username, password) => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, username, password)
    expect(screen.queryByRole('status')).toBeNull()
  })

  it('success then failed login clears the message', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'user@123', '12345')
    expect(screen.getByRole('status').textContent).toBe(NEW_TEXT)
    await login(user, 'user@123', 'wrong')
    expect(screen.queryByRole('status')).toBeNull()
  })

  it('success then success shows the message again', async () => {
    const user = userEvent.setup()
    render(<App />)
    await login(user, 'user@123', '12345')
    await login(user, 'user@123', '12345')
    expect(screen.getAllByRole('status')).toHaveLength(1)
    expect(screen.getByRole('status').textContent).toBe(NEW_TEXT)
  })
})
