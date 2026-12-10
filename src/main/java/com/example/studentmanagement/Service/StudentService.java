package com.example.studentmanagement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.Exception.ResourceNotFoundException;
import com.example.studentmanagement.Models.CourseModel;
import com.example.studentmanagement.Models.StudentModel;
import com.example.studentmanagement.Models.UserModel;
import com.example.studentmanagement.Repo.CourseRepo;
import com.example.studentmanagement.Repo.StudentRepo;
import com.example.studentmanagement.Repo.UserRepo;

@Service 
public class StudentService 
{
    @Autowired 
    private StudentRepo studentRepo;

    @Autowired
    private CourseRepo courseRepo;


    @Autowired
    private UserRepo userRepo;

    //add student--------
    public StudentModel addStudent(StudentModel student)
    {
        if(student.getUser() !=null)
        {
            UserModel user=userRepo.findById(student.getUser().getId())
            .orElseThrow(
                () -> new ResourceNotFoundException
                (
                    "User not found with id: " + student.getUser().getId()
                )
            );

            student.setUser(user);
        }

        // Student-Course relationship
        if(student.getCourses() != null)
        {
            List<CourseModel> courses = student.getCourses()
            .stream()
            .map(CourseModel::getId)
            .map(courseId -> courseRepo.findById(courseId)
                .orElseThrow(
                    () -> new ResourceNotFoundException
                    (
                        "Course not found with id: " + courseId
                    )
                )
            )
            .toList();

            student.setCourses(courses);
        }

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


            if(updatedStudent.getUser() !=null)
            {
                UserModel user=userRepo.findById(updatedStudent.getUser().getId())
                .orElseThrow(
                    () -> new ResourceNotFoundException
                    ("User not found with id: " + updatedStudent.getUser().getId())
                );

                student.setUser(user);
            }

            else
            {
                student.setUser(null);
            }


        if(updatedStudent.getCourses() !=null)
        {
            List<CourseModel> courses = updatedStudent.getCourses()
            .stream()
            .map(CourseModel::getId)
            .map(courseId -> courseRepo.findById(courseId)
                .orElseThrow(
                    () -> new ResourceNotFoundException(
                        "Course not found with id: " + courseId
                    )
                )
            )
            .toList();

            student.setCourses(courses);
        }

        else
        {
            student.setCourses(List.of());
        }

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
