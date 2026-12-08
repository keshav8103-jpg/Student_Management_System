package com.example.studentmanagement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.Exception.ResourceNotFoundException;
import com.example.studentmanagement.Models.CourseModel;
import com.example.studentmanagement.Repo.CourseRepo;

@Service 
public class CourseService 
{
    @Autowired 
    private CourseRepo courseRepo;

    //add course------
    public CourseModel addCourse(CourseModel course)
    {
        return courseRepo.save(course);
    }

    //get course------
    public List<CourseModel> getAllCourse()
    {
        return courseRepo.findAll();
    }

    //get course by id------
    public CourseModel getCourseById(Long id)
    {
        return courseRepo.findById(id)
        .orElseThrow(
            () -> new ResourceNotFoundException
            ("Course not found with id: "+ id)
        );
    }

    //update course------
    public CourseModel updateCourse(Long id,CourseModel updateCourse)
    {
       CourseModel course=courseRepo.findById(id)
       .orElseThrow(
            () -> new ResourceNotFoundException
            ("Course not found with id: "+ id)
        );

        course.setCourseName(updateCourse.getCourseName());
        course.setDescription(updateCourse.getDescription());
        course.setDuration(updateCourse.getDuration());
        course.setCourseFee(updateCourse.getCourseFee());

        return courseRepo.save(course);
    }

    //delete course--------
    public String deleteCourse(Long id)
    {
        CourseModel course=courseRepo.findById(id)
        .orElseThrow(
            () -> new ResourceNotFoundException
            ("Course not found with id: "+id)
        );

        courseRepo.delete(course);

        return "Course deleted successfully";
    }
}
