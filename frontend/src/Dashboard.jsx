
import './Dashboard.css'

function Dashboard() {
  return (
    <div className="dashboard">

      <aside className="sidebar">
        <h2>Student MS</h2>

        <nav>
          <a className="active">Dashboard</a>
          <a>Students</a>
          <a>Courses</a>
          <a>Users</a>
        </nav>

        <button className="logout-btn">Logout</button>
      </aside>

      <main className="main-content">

        <header className="topbar">
          <div>
            <h1>Dashboard</h1>
            <p>Welcome back! Here's your overview.</p>
          </div>
          <div className="profile">Admin</div>
        </header>

        <section className="stats">

          <div className="stat-card">
            <span>Total Students</span>
            <h2>120</h2>
            <p>Registered students</p>
          </div>

          <div className="stat-card">
            <span>Total Courses</span>
            <h2>12</h2>
            <p>Available courses</p>
          </div>

          <div className="stat-card">
            <span>Total Users</span>
            <h2>135</h2>
            <p>System users</p>
          </div>

        </section>

        <section className="recent-section">
          <h2>Recent Students</h2>

          <div className="table-container">
            <table>
              <thead>
                <tr>
                  <th>Student Name</th>
                  <th>Email</th>
                  <th>Address</th>
                  <th>Status</th>
                </tr>
              </thead>

              <tbody>
                <tr>
                  <td>Rahul Sharma</td>
                  <td>rahul@gmail.com</td>
                  <td>Indore</td>
                  <td><span className="status">Active</span></td>
                </tr>

                <tr>
                  <td>Amit Verma</td>
                  <td>amit@gmail.com</td>
                  <td>Indore</td>
                  <td><span className="status">Active</span></td>
                </tr>

                <tr>
                  <td>Priya Sharma</td>
                  <td>priya@gmail.com</td>
                  <td>Bhopal</td>
                  <td><span className="status">Active</span></td>
                </tr>
              </tbody>
            </table>
          </div>
        </section>

      </main>
    </div>
  )
}

export default Dashboard
