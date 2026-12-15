package com.example.studentmanagement.Service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.Dto.LoginDto;
import com.example.studentmanagement.Exception.DuplicateEmailException;
import com.example.studentmanagement.Exception.InvalidCredentialsException;
import com.example.studentmanagement.Exception.ResourceNotFoundException;
import com.example.studentmanagement.Models.UserModel;
import com.example.studentmanagement.Repo.UserRepo;


@Service
public class UserService implements UserDetailsService
{


    @Autowired 
    private UserRepo userRepo;


    @Autowired
    private PasswordEncoder passwordEncoder;


    //add user----------
    public UserModel addUser(UserModel user)
    {
        if(userRepo.existsByEmail(user.getEmail()))
        {
            throw new DuplicateEmailException
            ("Email already exists: "+user.getEmail());
        }

    
        String encodedPassword=passwordEncoder.encode(user.getPassword());

        user.setPassword(encodedPassword);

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


        if(userRepo.existsByEmail(updateUser.getEmail())
           && !user.getEmail().equals(updateUser.getEmail()))
        {
            throw new DuplicateEmailException
            ("Email already exists: "+ updateUser.getEmail());
        }

        user.setName(updateUser.getName());
        user.setEmail(updateUser.getEmail());
        user.setRole(updateUser.getRole());


        String encodedPassword=passwordEncoder.encode(updateUser.getPassword());

        user.setPassword(encodedPassword);

        return userRepo.save(user);
    }


    public boolean loginUser(LoginDto loginDto)
    {
        
        UserModel user=userRepo.findByEmail(loginDto.getEmail());

        if(user==null)
        {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        boolean isPasswordMatch=passwordEncoder.matches
            (
               loginDto.getPassword(),
                user.getPassword()
            );   

        if(!isPasswordMatch)
        {
            throw new InvalidCredentialsException("Invalid Password or password");
        }

        return true;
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



    //user details load karna email se database me 
    @Override
    public UserDetails loadUserByUsername(String email)
        throws UsernameNotFoundException

    {
        UserModel user=userRepo.findByEmail(email);
        
        if(user==null)
        {
            throw new UsernameNotFoundException("User not found: "+ email);
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();
    }

}