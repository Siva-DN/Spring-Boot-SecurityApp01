package com.vcube.SpringbootSecurityApp02.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoContoller {

	@GetMapping("/public")
	String publicApi() {

		return "public Api called";

	}

	@GetMapping("/user")
	String userApi() {

		return "user Api called";

	}

	@GetMapping("/admin")
	String adminApi() {

		return "Admin Api called";

	}

}
