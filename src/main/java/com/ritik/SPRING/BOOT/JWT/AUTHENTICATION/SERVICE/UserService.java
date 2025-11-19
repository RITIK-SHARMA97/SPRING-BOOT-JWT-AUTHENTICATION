package com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.SERVICE;

import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.ENTITY.User;
import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.REPOSITORY.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public User signup(String username , String password){
        if(userRepository.findByUsername(username).isPresent()){
            throw  new RuntimeException("Username already exist");
        }

        User user =User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .role("Role_User")
                .build();

        return  userRepository.save(user);
    }
    public User findByUsername(String username){
        return  userRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("User not found"));
    }
}
