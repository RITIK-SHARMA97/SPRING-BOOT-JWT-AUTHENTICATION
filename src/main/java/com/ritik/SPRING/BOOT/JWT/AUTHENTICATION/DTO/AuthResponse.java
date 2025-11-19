package com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {

    private String token;
}
//This class is sent back to the client after login.
//
//        Purpose
//
//Return the JWT token to the client.