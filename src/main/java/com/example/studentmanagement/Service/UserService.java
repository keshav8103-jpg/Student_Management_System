package com.example.studentmanagement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.Exception.ResourceNotFoundException;
import com.example.studentmanagement.Models.UserModel;
import com.example.studentmanagement.Repo.UserRepo;


@Service
public class UserService
{
    @Autowired 
    private UserRepo userRepo;


    //add user----------
    public UserModel addUser(UserModel user)
    {
        return userRepo.save(user);
    }

    //get user----------
    public List<UserModel> getAllUser()
    {
        return userRepo.findAll();
    }

    //get user by id------
    public UserModel getUserById(Long id)
    {
        return userRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException
            ("User not found with id: "+ id)
        );
    }

    //update user-------
    public UserModel updateUser(Long id,UserModel updateUser)
    {
        UserModel user=userRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException
            ("User not found with id:" + id)
        );

        user.setName(updateUser.getName());
        user.setEmail(updateUser.getEmail());
        user.setRole(updateUser.getRole());
        user.setPassword(updateUser.getPassword());

        return userRepo.save(user);
    }

    //delet user--------
    public String deleteUser(Long id)
    {
        UserModel existUser=userRepo.findById(id)
        .orElseThrow(() ->new ResourceNotFoundException
            ("User not found with id:"+ id)
        );
        
        userRepo.delete(existUser);
        return "Delete user Successfully";
    }

}