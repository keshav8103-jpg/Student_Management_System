package com.example.studentmanagement.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentmanagement.Models.CourseModel;

public interface CourseRepo extends JpaRepository <CourseModel, Long>
{

    
}