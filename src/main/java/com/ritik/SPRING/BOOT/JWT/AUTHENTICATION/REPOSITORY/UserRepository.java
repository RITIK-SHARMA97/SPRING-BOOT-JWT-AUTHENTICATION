package com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.REPOSITORY;

import com.ritik.SPRING.BOOT.JWT.AUTHENTICATION.ENTITY.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);
}