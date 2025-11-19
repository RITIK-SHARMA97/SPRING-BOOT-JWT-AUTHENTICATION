package com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class SignUpRequest {

    private  String username;

    private String password;

}

//This class is used when a new user registers
//Purpose

//It contains all the information your API needs to create a new user.

//What happens when you send SignupRequest
//
//User enters name, email, password
//
//Backend receives SignupRequest
//
//Backend checks if email exists
//
//Backend encrypts password (BCrypt)
//
//Backend saves user into database