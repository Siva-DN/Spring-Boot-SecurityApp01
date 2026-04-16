package com.vcube.SpringbootSecurityApp.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.SpringbootSecurityApp.dto.LoginRequest;

@RestController
public class AuthenController {

	@PostMapping("/login")
	public String login(@RequestBody LoginRequest loginRequest) {

		if (loginRequest.getUsername().equalsIgnoreCase("siva") && loginRequest.getPassword().equals("Siva@123")) {

			String token = JwtUtill.generateToken(loginRequest.getUsername());
			return "JWT Token:" + token;

		} else {
			return "Invalid user credentials";

		}

	}

}
