package com.databaseauth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.databaseauth.model.MyUser;
import com.databaseauth.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@PostMapping("/signup")
	public MyUser register(@RequestBody MyUser user) {
		user.setUsername(user.getUsername());
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole(user.getRole());
		
		return ((CrudRepository<MyUser, Long>) userRepository).save(user); // CrudRepository casting is done to userRepository to save the user to db.
	}
	
//	@PostMapping("/login")
//	public MyUser login()
	@GetMapping("/user")
	public String helloUser() {
		return "Hello user!";
	}
}
