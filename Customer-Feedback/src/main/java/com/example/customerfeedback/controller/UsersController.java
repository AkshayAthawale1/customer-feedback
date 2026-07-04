package com.example.customerfeedback.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.customerfeedback.dto.UserDto;
import com.example.customerfeedback.entity.User;
import com.example.customerfeedback.service.UserService;

@Controller
public class UsersController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public String loginPage() {
		return "userLoginPage";
	}
	
	@PostMapping("/login")
	public String saveUserInfoEx(@ModelAttribute("user") User user )  {
		System.out.println("in the postmapping"+user);
//		userService.SaveUserLogins(user);
		return "redirect:/";
	}
	
	@GetMapping("/registrationPage")
	public String getRegistrationPage()  {
		System.out.println("in the getRegistrationPage");
//		userService.SaveUserLogins(user);
		return "registrationPage";
	}

	
	@PostMapping("/saveUserInfo")
	public String saveUserInfo(@ModelAttribute("user") UserDto user)  {
		System.out.println("in the postmapping"+user);
		userService.SaveUserDetails(user);
		return "feedBackForm";
	}
}
