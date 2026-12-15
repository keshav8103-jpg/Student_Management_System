
import { useState } from 'react'
import Students from './Students'
import Courses from './Courses'
import Users from './Users'
import Login from './Login'
import Dashboard from './Dashboard'
import './App.css'

function App() {
  const [isLoggedIn, setIsLoggedIn] = useState(false)
  const [activePage, setActivePage] = useState('students')
  const [token, setToken] = useState('')
  const [role, setRole] = useState('')

  const handleLogin = async (loginData) => {
    try {
      const response = await fetch('http://localhost:8080/api/login', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(loginData),
      })

      const data = await response.text()

      if (!response.ok) {
        alert('Invalid email or password')
        return
      }

      const jwtToken = data.trim()

      if (!jwtToken) {
        alert('Login failed: Token not received')
        return
      }

      const payload = JSON.parse(atob(jwtToken.split('.')[1]))
      const userRole = payload.role || payload.authorities?.[0] || ''

      setToken(jwtToken)
      setRole(userRole)
      setIsLoggedIn(true)
      setActivePage('dashboard')
    } catch (error) {
      alert('Backend connection failed')
      console.error(error)
    }
  }

  const handleLogout = () => {
    setIsLoggedIn(false)
    setToken('')
    setRole('')
    setActivePage('dashboard')
  }

  if (!isLoggedIn) {
    return <Login onLogin={handleLogin} />
  }

  return (
    <div className="app-layout">
      <aside className="sidebar">
        <h2>Student MS</h2>

        <nav>
          <button
            className={activePage === 'dashboard' ? 'nav-link active' : 'nav-link'}
            onClick={() => setActivePage('dashboard')}
          >
            Dashboard
          </button>

          <button
            className={activePage === 'students' ? 'nav-link active' : 'nav-link'}
            onClick={() => setActivePage('students')}
          >
            Students
          </button>

          <button
            className={activePage === 'courses' ? 'nav-link active' : 'nav-link'}
            onClick={() => setActivePage('courses')}
          >
            Courses
          </button>

          {role.includes('ADMIN') && (
            <button
              className={activePage === 'users' ? 'nav-link active' : 'nav-link'}
              onClick={() => setActivePage('users')}
            >
              Users
            </button>
          )}
        </nav>

        <button className="logout-btn" onClick={handleLogout}>
          Logout
        </button>
      </aside>

      <main className="app-content">
        {activePage === 'dashboard' && <Dashboard />}
        {activePage === 'students' && <Students token={token} />}
        {activePage === 'courses' && <Courses token={token} />}
        {activePage === 'users' && role.includes('ADMIN') && <Users token={token} />}
      </main>
    </div>
  )
}

export default App
