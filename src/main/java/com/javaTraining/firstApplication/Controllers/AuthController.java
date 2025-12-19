package com.javaTraining.firstApplication.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaTraining.firstApplication.DTO.LoginRequestDTO;
import com.javaTraining.firstApplication.DTO.SignupRequestDTO;
import com.javaTraining.firstApplication.Service.AuthService;
import com.javaTraining.firstApplication.models.User;

@RestController
@RequestMapping("/auth")
public class AuthController {
@Autowired
private AuthService authService;
@PostMapping("/signup")
public User signup(@RequestBody SignupRequestDTO dto) {
	return authService.signup(dto);
}
public String login(@RequestBody LoginRequestDTO dto) {
	return authService.login(dto);
}


}
