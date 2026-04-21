package com.basicauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MyAuthController {
	
	@GetMapping("/public/hello")
	public String publicHello() {
		return "Hello public!";
	}
	
	@GetMapping("/user/hello")
	public String userHello() {
		return "Hello user!";
	}
	
	@GetMapping("/admin/hello")
	public String adminHello() {
		return "Hello admin!";
	}
}
