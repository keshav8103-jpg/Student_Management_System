
import { useState } from 'react'
import './Users.css'

function Users() {
  const [showForm, setShowForm] = useState(false)
  const [editingUser, setEditingUser] = useState(null)

  const [users, setUsers] = useState([
    {
      id: 1,
      name: 'Rahul Sharma',
      email: 'rahul@gmail.com',
      role: 'ADMIN',
      password: 'admin123',
    },
    {
      id: 2,
      name: 'Amit Verma',
      email: 'amit@gmail.com',
      role: 'STUDENT',
      password: 'amit123',
    },
    {
      id: 3,
      name: 'Priya Sharma',
      email: 'priya@gmail.com',
      role: 'STUDENT',
      password: 'priya123',
    },
  ])

  const handleSave = (e) => {
    e.preventDefault()

    const formData = new FormData(e.target)

    const user = {
      name: formData.get('name'),
      email: formData.get('email'),
      role: formData.get('role'),
      password: formData.get('password'),
    }

    if (editingUser) {
      setUsers(
        users.map((u) =>
          u.id === editingUser.id
            ? {
                ...user,
                id: u.id,
                password: user.password || u.password,
              }
            : u
        )
      )
      setEditingUser(null)
    } else {
      setUsers([
        ...users,
        { ...user, id: Date.now() },
      ])
    }

    setShowForm(false)
  }

  const handleEdit = (user) => {
    setEditingUser(user)
    setShowForm(true)
  }

  const handleDelete = (id) => {
    setUsers(users.filter((user) => user.id !== id))
  }

  const handleClose = () => {
    setShowForm(false)
    setEditingUser(null)
  }

  if (showForm) {
    return (
      <div className="users-page">
        <div className="user-form-card">
          <div className="user-form-header">
            <h2>{editingUser ? 'Edit User' : 'Add New User'}</h2>
            <button className="user-close-btn" onClick={handleClose}>
              ×
            </button>
          </div>

          <form onSubmit={handleSave}>
            <div className="user-input-group">
              <label>Name</label>
              <input
                name="name"
                type="text"
                defaultValue={editingUser?.name || ''}
                placeholder="Enter name"
                required
              />
            </div>

            <div className="user-input-group">
              <label>Email</label>
              <input
                name="email"
                type="email"
                defaultValue={editingUser?.email || ''}
                placeholder="Enter email"
                required
              />
            </div>

            <div className="user-input-group">
              <label>Role</label>
              <select
                name="role"
                defaultValue={editingUser?.role || 'STUDENT'}
                required
              >
                <option value="ADMIN">ADMIN</option>
                <option value="STUDENT">STUDENT</option>
              </select>
            </div>

            <div className="user-input-group">
              <label>Password</label>
              <input
                name="password"
                type="password"
                placeholder={editingUser ? 'Leave blank to keep current password' : 'Enter password'}
                required={!editingUser}
              />
            </div>

            <div className="user-form-buttons">
              <button
                type="button"
                className="user-cancel-btn"
                onClick={handleClose}
              >
                Cancel
              </button>

              <button type="submit" className="user-save-btn">
                {editingUser ? 'Update User' : 'Save User'}
              </button>
            </div>
          </form>
        </div>
      </div>
    )
  }

  return (
    <div className="users-page">
      <div className="users-top">
        <div>
          <h1>Users</h1>
          <p>Manage all registered users</p>
        </div>

        <button
          className="user-add-btn"
          onClick={() => setShowForm(true)}
        >
          + Add User
        </button>
      </div>

      <div className="users-list-card">
        <div className="users-list-header">
          <h2>All Users</h2>
          <span>Total Users: {users.length}</span>
        </div>

        <div className="users-table-container">
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Role</th>
                <th>Actions</th>
              </tr>
            </thead>

            <tbody>
              {users.map((user) => (
                <tr key={user.id}>
                  <td>{user.id}</td>
                  <td>{user.name}</td>
                  <td>{user.email}</td>
                  <td>
                    <span className={user.role === 'ADMIN' ? 'admin-role' : 'student-role'}>
                      {user.role}
                    </span>
                  </td>
                  <td>
                    <button
                      className="user-edit-btn"
                      onClick={() => handleEdit(user)}
                    >
                      Edit
                    </button>

                    <button
                      className="user-delete-btn"
                      onClick={() => handleDelete(user.id)}
                    >
                      Delete
                    </button>
                  </td>
                </tr>
              ))}

              {users.length === 0 && (
                <tr>
                  <td colSpan="5" className="no-users">
                    No users available
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  )
}

export default Users
