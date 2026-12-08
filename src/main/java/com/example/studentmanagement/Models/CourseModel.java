package com.example.studentmanagement.Models;
import jakarta.persistence.GenerationType;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Setter
@Getter
@NoArgsConstructor 

public class CourseModel 
{
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;
    private String courseName;
    private String description;
    private String duration;
    private double courseFee;

    @ManyToMany(mappedBy = "courses")
    private List<StudentModel> students;

}
