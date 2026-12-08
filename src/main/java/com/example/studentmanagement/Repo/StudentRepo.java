package com.example.studentmanagement.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentmanagement.Models.StudentModel;

public interface StudentRepo extends JpaRepository <StudentModel, Long> 
{

    
} 