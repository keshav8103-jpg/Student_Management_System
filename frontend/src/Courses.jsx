
import { useState } from 'react'
import './Courses.css'

function Courses() {
  const [showForm, setShowForm] = useState(false)
  const [editingCourse, setEditingCourse] = useState(null)

  const [courses, setCourses] = useState([
    {
      id: 1,
      courseName: 'Java Full Stack',
      description: 'Java, Spring Boot and React',
      duration: '6 Months',
      courseFee: 25000,
    },
    {
      id: 2,
      courseName: 'Python Development',
      description: 'Python and Django',
      duration: '4 Months',
      courseFee: 18000,
    },
    {
      id: 3,
      courseName: 'Web Development',
      description: 'HTML, CSS and JavaScript',
      duration: '3 Months',
      courseFee: 15000,
    },
  ])

  const handleSave = (e) => {
    e.preventDefault()

    const formData = new FormData(e.target)

    const course = {
      courseName: formData.get('courseName'),
      description: formData.get('description'),
      duration: formData.get('duration'),
      courseFee: Number(formData.get('courseFee')),
    }

    if (editingCourse) {
      setCourses(
        courses.map((c) =>
          c.id === editingCourse.id
            ? { ...course, id: c.id }
            : c
        )
      )
      setEditingCourse(null)
    } else {
      setCourses([
        ...courses,
        { ...course, id: Date.now() },
      ])
    }

    setShowForm(false)
  }

  const handleEdit = (course) => {
    setEditingCourse(course)
    setShowForm(true)
  }

  const handleDelete = (id) => {
    setCourses(courses.filter((course) => course.id !== id))
  }

  const handleClose = () => {
    setShowForm(false)
    setEditingCourse(null)
  }

  if (showForm) {
    return (
      <div className="courses-page">
        <div className="course-form-card">
          <div className="course-header">
            <h2>{editingCourse ? 'Edit Course' : 'Add New Course'}</h2>
            <button className="course-close-btn" onClick={handleClose}>
              ×
            </button>
          </div>

          <form onSubmit={handleSave}>
            <div className="course-input-group">
              <label>Course Name</label>
              <input
                name="courseName"
                type="text"
                defaultValue={editingCourse?.courseName || ''}
                placeholder="Enter course name"
                required
              />
            </div>

            <div className="course-input-group">
              <label>Description</label>
              <textarea
                name="description"
                defaultValue={editingCourse?.description || ''}
                placeholder="Enter course description"
                required
              />
            </div>

            <div className="course-input-group">
              <label>Duration</label>
              <input
                name="duration"
                type="text"
                defaultValue={editingCourse?.duration || ''}
                placeholder="Example: 6 Months"
                required
              />
            </div>

            <div className="course-input-group">
              <label>Course Fee</label>
              <input
                name="courseFee"
                type="number"
                min="0"
                defaultValue={editingCourse?.courseFee ?? ''}
                placeholder="Enter course fee"
                required
              />
            </div>

            <div className="course-form-buttons">
              <button type="button" className="course-cancel-btn" onClick={handleClose}>
                Cancel
              </button>

              <button type="submit" className="course-save-btn">
                {editingCourse ? 'Update Course' : 'Save Course'}
              </button>
            </div>
          </form>
        </div>
      </div>
    )
  }

  return (
    <div className="courses-page">
      <div className="courses-top">
        <div>
          <h1>Courses</h1>
          <p>Manage all available courses</p>
        </div>

        <button
          className="course-add-btn"
          onClick={() => setShowForm(true)}
        >
          + Add Course
        </button>
      </div>

      <div className="courses-list-card">
        <div className="courses-list-header">
          <h2>All Courses</h2>
          <span>Total Courses: {courses.length}</span>
        </div>

        <div className="courses-table-container">
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Course Name</th>
                <th>Description</th>
                <th>Duration</th>
                <th>Fee</th>
                <th>Actions</th>
              </tr>
            </thead>

            <tbody>
              {courses.map((course) => (
                <tr key={course.id}>
                  <td>{course.id}</td>
                  <td>{course.courseName}</td>
                  <td>{course.description}</td>
                  <td>{course.duration}</td>
                  <td>₹{course.courseFee}</td>
                  <td>
                    <button
                      className="course-edit-btn"
                      onClick={() => handleEdit(course)}
                    >
                      Edit
                    </button>

                    <button
                      className="course-delete-btn"
                      onClick={() => handleDelete(course.id)}
                    >
                      Delete
                    </button>
                  </td>
                </tr>
              ))}

              {courses.length === 0 && (
                <tr>
                  <td colSpan="6" className="no-courses">
                    No courses available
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

export default Courses
