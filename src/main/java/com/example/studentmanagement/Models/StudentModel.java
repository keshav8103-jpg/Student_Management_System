package com.example.studentmanagement.Models;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Setter 
@Getter 
@NoArgsConstructor 

public class StudentModel 
{

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentName;
    private String phone;
    private String email;
    private String gender;
    private String address;
    private LocalDate admissionDate;
    
    @OneToOne 
    private UserModel user;
    
    @ManyToMany
    private List<CourseModel> courses;

}
