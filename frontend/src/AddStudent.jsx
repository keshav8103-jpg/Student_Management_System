
import './AddStudent.css'

function AddStudent({ onClose, onSave }) {
  const handleSubmit = (e) => {
    e.preventDefault()

    const formData = new FormData(e.target)

    const student = {
      name: formData.get('name'),
      phone: formData.get('phone'),
      email: formData.get('email'),
      gender: formData.get('gender'),
      address: formData.get('address'),
      admissionDate: formData.get('admissionDate'),
      userId: formData.get('userId'),
      courseIds: formData.get('courseIds'),
    }

    onSave(student)
  }

  return (
    <div className="add-student-page">
      <div className="add-student-card">
        <div className="add-student-header">
          <h2>Add New Student</h2>
          <button className="close-btn" onClick={onClose}>×</button>
        </div>

        <form onSubmit={handleSubmit}>
          <div className="student-form-grid">
            <div className="student-input-group">
              <label>Student Name</label>
              <input name="name" type="text" placeholder="Enter student name" required />
            </div>

            <div className="student-input-group">
              <label>Phone</label>
              <input name="phone" type="tel" placeholder="Enter phone number" required />
            </div>

            <div className="student-input-group">
              <label>Email</label>
              <input name="email" type="email" placeholder="Enter email" required />
            </div>

            <div className="student-input-group">
              <label>Gender</label>
              <select name="gender" defaultValue="" required>
                <option value="" disabled>Select gender</option>
                <option>Male</option>
                <option>Female</option>
                <option>Other</option>
              </select>
            </div>

            <div className="student-input-group">
              <label>Address</label>
              <input name="address" type="text" placeholder="Enter address" required />
            </div>

            <div className="student-input-group">
              <label>Admission Date</label>
              <input name="admissionDate" type="date" required />
            </div>

            <div className="student-input-group">
              <label>User ID</label>
              <input name="userId" type="number" placeholder="Enter user ID" />
            </div>

            <div className="student-input-group">
              <label>Course IDs</label>
              <input name="courseIds" type="text" placeholder="Example: 1, 2, 3" />
            </div>
          </div>

          <div className="student-form-buttons">
            <button type="button" className="cancel-btn" onClick={onClose}>
              Cancel
            </button>
            <button type="submit" className="save-btn">
              Save Student
            </button>
          </div>
        </form>
      </div>
    </div>
  )
}

export default AddStudent
