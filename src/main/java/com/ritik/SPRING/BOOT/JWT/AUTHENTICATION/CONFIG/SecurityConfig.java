package com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.CONFIG;

import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.SECURITY.JwtAuthFilter;
import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.SECURITY.JwtUtil;
import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.SECURITY.UserDetailsImpl;
import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.SERVICE.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtUtil jwtUtil;
    private final UserService userService;

    @Bean
    public BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    @Bean
    public UserDetailsService userDetailsService(){
        return username -> new UserDetailsImpl(userService.findByUsername(username));

    }

    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService());
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        JwtAuthFilter jwtAuthFilter = new JwtAuthFilter(jwtUtil,userDetailsService());

        http.csrf(csrf->csrf.disable())
                .authorizeHttpRequests(authorize->authorize.requestMatchers("/api/auth/**").permitAll()
                        .anyRequest().authenticated()
                )
                .authenticationProvider(authenticationProvider()).addFilterBefore(jwtAuthFilter,
                        UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
