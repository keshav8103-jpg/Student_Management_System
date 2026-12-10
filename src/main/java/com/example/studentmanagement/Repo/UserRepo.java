package com.example.studentmanagement.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentmanagement.Models.UserModel;

public interface UserRepo extends JpaRepository <UserModel, Long> 
{

   boolean existsByEmail(String email);

   
   UserModel findByEmail(String email);
}
