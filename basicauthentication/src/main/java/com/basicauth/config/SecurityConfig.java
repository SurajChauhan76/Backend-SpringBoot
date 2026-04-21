package com.basicauth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth -> auth.requestMatchers("/api/public/**").permitAll()       // // open endpoints:accessible without login
				.requestMatchers("/api/user/**").hasRole("USER")  // only user can have access to this endpoint
				.requestMatchers("/api/admin/**").hasRole("ADMIN") // only admin can have access to this endpoint

				.anyRequest().authenticated() // everything else requires login / authentication via Basic Auth
		).httpBasic(Customizer.withDefaults()); // Spring security 6+ style: enable HTTP Basic Authentication
		return http.build();
	}

// Creating In-Memory Users: For testing

	@Bean
	public UserDetailsService users(PasswordEncoder encoder) {
		UserDetails user = User.withUsername("Suraj").password(encoder.encode("12345")).roles("USER").build();

		UserDetails admin = User.withUsername("admin").password(encoder.encode("12345")).roles("ADMIN").build();
		return new InMemoryUserDetailsManager(user, admin);
	}

	@Bean
	public PasswordEncoder encoder() {
		return new BCryptPasswordEncoder(); // This ensures passwords are hashed securely
	}
}