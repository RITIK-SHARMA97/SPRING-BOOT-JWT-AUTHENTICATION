package com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.CONTROLLER;

import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.DTO.AuthRequest;
import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.DTO.AuthResponse;
import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.DTO.SignUpRequest;
import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.ENTITY.User;
import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.SECURITY.JwtUtil;
import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.SERVICE.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/signup")
    public String signup(@RequestBody SignUpRequest req) {
        User user = userService.signup(req.getUsername(), req.getPassword());
        return "User created: " + user.getUsername();
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
            );
        } catch (Exception e) {
            throw new BadCredentialsException("Invalid username or password!");
        }

        String token = jwtUtil.generateToken(req.getUsername());
        return new AuthResponse(token);
    }
}
