import { useState, type FormEvent } from 'react'
import './App.css'

const VALID_USERNAME = 'user@123'
const VALID_PASSWORD = '12345'
const SUCCESS_MESSAGE = 'Valid user - Please Proceed to Login. Greetings!!!'
const MOCK_USERNAME = 'demo@example.test'
const MOCK_PASSWORD = 'DemoPass123!'
const MOCK_SUCCESS_MESSAGE = 'Valid user - Please Proceed to Login. Greetings Welcome In Buddy...!!!'

function App() {
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [result, setResult] = useState<string | null>(null)

  function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()

    setResult(null)

    if (
      username === VALID_USERNAME
      && password === VALID_PASSWORD
    ) {
      setResult(SUCCESS_MESSAGE)
    }

    if (
      username === MOCK_USERNAME
      && password === MOCK_PASSWORD
    ) {
      setResult(MOCK_SUCCESS_MESSAGE)
    }
  }

  return (
    <main className="login-page">
      <form className="login-form" noValidate onSubmit={handleSubmit}>
        <h1>Login</h1>

        <div className="form-field">
          <label htmlFor="username">Username</label>
          <input
            id="username"
            type="text"
            autoComplete="username"
            value={username}
            onChange={(event) => setUsername(event.target.value)}
          />
        </div>

        <div className="form-field">
          <label htmlFor="password">Password</label>
          <input
            id="password"
            type="password"
            autoComplete="current-password"
            value={password}
            onChange={(event) => setPassword(event.target.value)}
          />
        </div>

        <button type="submit">Login</button>
        {result !== null && <p role="status">{result}</p>}
      </form>
    </main>
  )
}

export default App