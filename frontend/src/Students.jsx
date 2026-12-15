
import { useState } from 'react'
import './Students.css'
import AddStudent from './AddStudent'

function Students() {
  const [showForm, setShowForm] = useState(false)
  const [editingStudent, setEditingStudent] = useState(null)

  const [students, setStudents] = useState([
    { id: 1, name: 'Rahul Sharma', email: 'rahul@gmail.com', phone: '9876543210', address: 'Indore' },
    { id: 2, name: 'Amit Verma', email: 'amit@gmail.com', phone: '9876543211', address: 'Indore' },
    { id: 3, name: 'Priya Sharma', email: 'priya@gmail.com', phone: '9876543212', address: 'Bhopal' },
  ])

  const handleSave = (student) => {
    if (editingStudent) {
      setStudents(
        students.map((s) =>
          s.id === editingStudent.id ? { ...student, id: s.id } : s
        )
      )
      setEditingStudent(null)
    } else {
      setStudents([...students, { ...student, id: Date.now() }])
    }

    setShowForm(false)
  }

  const handleDelete = (id) => {
    setStudents(students.filter((student) => student.id !== id))
  }

  const handleEdit = (student) => {
    setEditingStudent(student)
    setShowForm(true)
  }

  const handleClose = () => {
    setShowForm(false)
    setEditingStudent(null)
  }

  if (showForm) {
    return (
      <AddStudent
        onClose={handleClose}
        onSave={handleSave}
        editStudent={editingStudent}
      />
    )
  }

  return (
    <div className="students-page">
      <div className="students-header">
        <div>
          <h1>Students</h1>
          <p>Manage all registered students</p>
        </div>

        <button className="add-student-btn" onClick={() => setShowForm(true)}>
          + Add Student
        </button>
      </div>

      <div className="students-card">
        <div className="students-card-header">
          <h2>All Students</h2>
          <input type="text" placeholder="Search students..." />
        </div>

        <div className="students-table-container">
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Student Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Address</th>
                <th>Actions</th>
              </tr>
            </thead>

            <tbody>
              {students.map((student) => (
                <tr key={student.id}>
                  <td>{student.id}</td>
                  <td>{student.name}</td>
                  <td>{student.email}</td>
                  <td>{student.phone}</td>
                  <td>{student.address}</td>
                  <td>
                    <button
                      className="edit-btn"
                      onClick={() => handleEdit(student)}
                    >
                      Edit
                    </button>

                    <button
                      className="delete-btn"
                      onClick={() => handleDelete(student.id)}
                    >
                      Delete
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  )
}

export default Students
