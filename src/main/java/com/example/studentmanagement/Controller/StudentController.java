package com.example.studentmanagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanagement.Models.StudentModel;
import com.example.studentmanagement.Service.StudentService;

import jakarta.validation.Valid;

@RestController 
@CrossOrigin("*")
@RequestMapping("/api/student")

public class StudentController 
{

    @Autowired 
    private StudentService studentService;

    //post mapping----
    @PostMapping 
    public StudentModel addStudent(@Valid @RequestBody StudentModel student)
    {
        return studentService.addStudent(student);
    }

    //get mapping----
    @GetMapping 
    public List<StudentModel> getAllStudent()
    {
        return studentService.getAllStudent();
    }

    //get student by id----
    @GetMapping("/{id}")
    public StudentModel getStudentById(@PathVariable Long id)
    {
    
        return studentService.getStudentById(id);
    }

    //put mapping-----
    @PutMapping("/{id}")
    public StudentModel updateStudent(@PathVariable Long id, @Valid @RequestBody StudentModel updatedStudent)
    {
        return studentService.updateStudent(id, updatedStudent);
    }

    // delete mapping----
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id)
    {
        return studentService.deleteStudent(id);
    }
    
}
