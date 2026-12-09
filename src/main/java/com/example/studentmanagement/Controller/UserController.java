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

import com.example.studentmanagement.Models.UserModel;
import com.example.studentmanagement.Service.UserService;

import jakarta.validation.Valid;

@RestController 
@CrossOrigin("*")
@RequestMapping("/api/user")
public class UserController 
{
    @Autowired 
    private UserService userService;


    //Post mapping------
    @PostMapping 
    public UserModel addUser(@Valid @RequestBody UserModel user)
    {
        return userService.addUser(user);
    }

    //Get mapping-------
    @GetMapping 
    public List<UserModel> getAllUser()
    {
        return userService.getAllUser();
    }

    //Get By Id---------
    @GetMapping("/{id}")
    public UserModel getUserById(@PathVariable Long id)
    {
        return userService.getUserById(id);
    }

    //update user-------
    @PutMapping("/{id}")
    public UserModel updateUser(@PathVariable Long id, @Valid @RequestBody UserModel user)
    {
        return userService.updateUser(id, user);
    }

    //delete user--------
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id)
    {
        return userService.deleteUser(id);
    }
}
