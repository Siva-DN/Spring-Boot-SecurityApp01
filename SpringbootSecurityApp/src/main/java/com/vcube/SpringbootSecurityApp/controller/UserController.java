package com.vcube.SpringbootSecurityApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	
	//Annotation which indicates that a method parameter should be bound to a web request header.
	@GetMapping("/profile")
	public String profile(@RequestHeader("Authorization") String authHeader) {

		if (authHeader == null || !authHeader.startsWith("Bearer")) {
			return "Token Missing";
		}

		String token = authHeader.substring(7);
		
//
		if (!JwtUtill.validateToken(token)) {
            return "Invalid Token";
        }

        String username = JwtUtill.extractUsername(token);

        return "Welcome " + username + " !! this is your profile data";
    }

}

