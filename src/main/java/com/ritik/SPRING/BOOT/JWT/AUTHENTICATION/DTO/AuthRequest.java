package com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.DTO;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuthRequest {

    private String username;
    private String password;
}

//This class is used when a user tries to login.
//Purpose
//
//It contains only email + password for authentication.