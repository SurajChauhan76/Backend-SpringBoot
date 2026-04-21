package com.databaseauth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.databaseauth.model.MyUser;
import com.databaseauth.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {  // Spring Security uses UserDetailsService to load user data.
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		MyUser user = userRepository.findByUsername(username)
						.orElseThrow(() -> new UsernameNotFoundException("User not found"));
		return User.withUsername(user.getUsername())
				.password(user.getPassword())
				.roles(user.getRole())
				.build();
	}
	

}
