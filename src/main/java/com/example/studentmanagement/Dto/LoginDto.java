package com.example.studentmanagement.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor

public class LoginDto 
{
    private String email;

    private String password;
}
