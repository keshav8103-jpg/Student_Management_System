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

import com.example.studentmanagement.Models.CourseModel;
import com.example.studentmanagement.Service.CourseService;

import jakarta.validation.Valid;

@RestController 
@CrossOrigin("*")
@RequestMapping("/api/course")

public class CourseController 
{
 
    @Autowired 
    private CourseService courseService;

    //add course------
    @PostMapping
    public CourseModel addCourse(@Valid @RequestBody CourseModel course)
    {
        return courseService.addCourse(course);
    }

    //get all course-----
    @GetMapping 
    public List<CourseModel> getCourse()
    {
        return courseService.getAllCourse();
    }

    //get course by id----
    @GetMapping("/{id}")
    public CourseModel getCourseById(@PathVariable Long id)
    {
        return courseService.getCourseById(id);
    }

    //update course------
    @PutMapping("/{id}")
    public CourseModel updateCourse(@PathVariable Long id, 
                                    @Valid @RequestBody CourseModel course)
    {
        return courseService.updateCourse(id, course);
    }

    //delete course-------
    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id)
    {
        return courseService.deleteCourse(id);
    }

}
