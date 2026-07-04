package com.example.customerfeedback.service;

import org.springframework.stereotype.Service;

import com.example.customerfeedback.dto.UserDto;

@Service
public interface UserService {

	void SaveUserDetails(UserDto user);
}
