package com.example.customerfeedback.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.customerfeedback.dto.UserDto;
import com.example.customerfeedback.entity.User;

@Repository
public interface UserRespo extends JpaRepository<User, Long> {

	Optional<User>  findByEmail(String email);
}
