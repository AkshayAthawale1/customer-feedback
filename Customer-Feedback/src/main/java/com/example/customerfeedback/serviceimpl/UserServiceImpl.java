package com.example.customerfeedback.serviceimpl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.customerfeedback.dto.UserDto;
import com.example.customerfeedback.entity.User;
import com.example.customerfeedback.repository.UserRespo;
import com.example.customerfeedback.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRespo userRepo;

	@Override
	public void SaveUserDetails(UserDto user) {
		// TODO Auto-generated method stub
		Optional<User> byEmail = userRepo.findByEmail(user.getEmail());
		User user2 = new User();
		if (byEmail.isEmpty()) {
			BeanUtils.copyProperties(user, user2);
		}

		userRepo.save(user2);

	}

}
