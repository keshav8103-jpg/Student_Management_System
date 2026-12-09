package com.example.studentmanagement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.Exception.ResourceNotFoundException;
import com.example.studentmanagement.Models.CourseModel;
import com.example.studentmanagement.Models.StudentModel;
import com.example.studentmanagement.Repo.CourseRepo;
import com.example.studentmanagement.Repo.StudentRepo;

@Service 
public class StudentService 
{
    @Autowired 
    private StudentRepo studentRepo;

    @Autowired
    private CourseRepo courseRepo;

    //add student--------
    public StudentModel addStudent(StudentModel student)
    {
        return studentRepo.save(student);
    }

    //get student--------
    public List<StudentModel> getAllStudent()
    {
        return studentRepo.findAll();
    }
    
    //get by id
    public StudentModel getStudentById(Long id)
    {
        return studentRepo.findById(id)
        .orElseThrow(
            () -> new ResourceNotFoundException
            ("Student not found with id: "+ id)
        );
    }
    
    //update student------
    public StudentModel updateStudent(Long id, StudentModel updatedStudent)
    {
        StudentModel student=studentRepo.findById(id)
        .orElseThrow(
            () -> new ResourceNotFoundException
            ("Student not found with id: "+id)
        );

            student.setStudentName(updatedStudent.getStudentName());
            student.setAddress(updatedStudent.getAddress());
            student.setPhone(updatedStudent.getPhone());
            student.setEmail(updatedStudent.getEmail());
            student.setGender(updatedStudent.getGender());
            student.setAdmissionDate(updatedStudent.getAdmissionDate());

            List<CourseModel> courses = courseRepo.findAllById
            (
                updatedStudent.getCourses()
                .stream()
                .map(CourseModel::getId)
                    .toList()
            );

            student.setCourses(courses);

            return studentRepo.save(student);
    }

    //delete student---------
    public String deleteStudent(Long id)
    {
        StudentModel student=studentRepo.findById(id)
        .orElseThrow(
            () -> new ResourceNotFoundException
            ("Student not found with id: "+id)
        );

        studentRepo.delete(student);

        return "Student deleted successfully";
    }
}
