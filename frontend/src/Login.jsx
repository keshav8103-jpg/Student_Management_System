
import './Login.css'

function Login({ onLogin }) {
  const handleSubmit = (e) => {
    e.preventDefault()

    const formData = new FormData(e.target)

    const loginData = {
      email: formData.get('email'),
      password: formData.get('password'),
    }

    onLogin(loginData)
  }

  return (
    <div className="login-page">
      <div className="login-card">
        <div className="login-heading">
          <h1>Student MS</h1>
          <p>Welcome back! Please login to your account.</p>
        </div>

        <form onSubmit={handleSubmit}>
          <div className="login-input-group">
            <label>Email Address</label>
            <input
              type="email"
              name="email"
              placeholder="Enter your email"
              required
            />
          </div>

          <div className="login-input-group">
            <label>Password</label>
            <input
              type="password"
              name="password"
              placeholder="Enter your password"
              required
            />
          </div>

          <button type="submit" className="login-btn">
            Login
          </button>
        </form>

        <p className="login-footer">
          Student Management System
        </p>
      </div>
    </div>
  )
}

export default Login
