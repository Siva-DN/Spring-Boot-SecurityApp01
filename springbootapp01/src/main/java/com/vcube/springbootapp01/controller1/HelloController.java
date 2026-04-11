package com.vcube.springbootapp01.controller1;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@RequestMapping("/hii")
	String hello() {
		return "Hello Have a good day";
	}

}