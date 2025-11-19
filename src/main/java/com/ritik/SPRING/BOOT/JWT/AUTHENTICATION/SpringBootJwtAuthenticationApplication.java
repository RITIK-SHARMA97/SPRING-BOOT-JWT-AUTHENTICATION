package com.ritik.SPRING.BOOT.JWT.AUTHENTICATION;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootJwtAuthenticationApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootJwtAuthenticationApplication.class, args);
	}

}
//Primary Objectives
//1. Understand How JWT Works Internally
//
//What a token contains
//
//How it is signed
//
//Why it’s secure
//
//How to validate it
//
//What is Secret Key, Claims, Signature, Expiry, etc.
//
//		2. Build a Real Authentication System
//
//You will create two major flows:
//
//Sign Up → Create new user → Save to DB
//
//Login → Verify credentials → Generate JWT token → Send token to client
//
//This is what every real-world app does (Zomato, Swiggy, Ola, Instagram, etc.).
//
//		✅ 3. Replace Sessions with Stateless Security
//
//Modern backend systems don’t use session IDs; they use stateless authentication.
//
//JWT allows this:
//
//No session stored in server memory
//
//Server verifies token on every request
//
//Extremely scalable
//
//You learn how to configure Spring Security to work in stateless mode.
//
//		✅ 4. Protect API Endpoints Using JWT
//
//You will:
//
//Create a JWTAuthFilter
//
//Extract token from request header
//
//Validate token
//
//Load user details
//
//Allow/deny access based on roles
//
//This teaches you how Spring Security filters work internally.
//
//✅ 5. Use a Fully-Functional Database-Backed User Table
//
//You learn:
//
//How to store user details
//
//Encrypt password using BCrypt
//
//Map User → Role
//
//Persist everything in a real MySQL/PostgreSQL/H2 DB
//
//This builds production-level understanding.
//
//		✅ 6. Implement Best Practices
//
//You learn real industry rules:
//
//Never store plain passwords
//
//Use short expiry for tokens
//
//Add error handling for expired/invalid tokens
//
//Use security filter chains properly
//
//📌 In simple words:
//		👉 This project teaches you exactly how modern login systems work in real companies,
//
//from Sign Up → Login → JWT Token → Authorization → Role-based Access → Error Handling.
//
//		🧠 After completing this project, you will be able to:
//
//		✔ Build full authentication for any backend
//✔ Secure REST APIs with JWT
//✔ Understand Spring Security architecture
//✔ Create scalable, stateless applications
//✔ Impress interviews with real-world security knowledge