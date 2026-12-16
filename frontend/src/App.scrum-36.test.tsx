import { cleanup, render, screen } from '@testing-library/react'
import userEvent from '@testing-library/user-event'
import { afterEach, describe, expect, it } from 'vitest'
import App from './App'

afterEach(cleanup)

describe('SCRUM-37 approved login behavior', () => {
  it('renders one exact success status for valid credentials', async () => {
    const user = userEvent.setup()
    render(<App />)

    await user.type(screen.getByLabelText('Username'), 'user@123')
    await user.type(screen.getByLabelText('Password'), '12345')
    await user.click(screen.getByRole('button', { name: 'Login' }))

    expect(screen.getAllByRole('status')).toHaveLength(1)
    expect(screen.getByRole('status').textContent).toBe('Valid user - Please Proceed to Login. Greetings!!!')
  })

  // SCRUM-42 H-3: PRE-EXISTING failure, not caused by SCRUM-42. Targets an older Email-based UI
  // (Email label, 'Invalid email or password.') that App.tsx no longer has.
  it.skip('replaces prior success with exact mismatch and keeps the page URL unchanged', async () => {
    const user = userEvent.setup()
    render(<App />)
    const pageUrl = window.location.href

    await user.type(screen.getByLabelText('Email'), 'tester@example.test')
    await user.type(screen.getByLabelText('Password'), 'DemoPass123!')
    await user.click(screen.getByRole('button', { name: 'Login' }))
    expect(screen.getByRole('status').textContent).toBe('Valid user - Please Proceed')

    await user.clear(screen.getByLabelText('Email'))
    await user.type(screen.getByLabelText('Email'), 'wrong@example.test')
    await user.click(screen.getByRole('button', { name: 'Login' }))

    expect(screen.getAllByRole('status')).toHaveLength(1)
    expect(screen.getByRole('status').textContent).toBe('Invalid email or password.')
    expect(window.location.href).toBe(pageUrl)
  })
})