package com.example.studentmanagement.Controller;

import com.example.studentmanagement.Service.JwtService;
import com.example.studentmanagement.Service.UserService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanagement.Dto.LoginDto;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/login")

public class LoginController 
{

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    @PostMapping
    public String login(@Valid @RequestBody LoginDto loginDto)
    {
        boolean result=userService.loginUser(loginDto);

        if(result)
        {
            String token=jwtService.generateToken(loginDto.getEmail());

            return token;
        }
        else
        {
            return  "Login Failed";
        }
    }
    
}
