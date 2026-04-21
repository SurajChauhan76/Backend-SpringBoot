package com.databaseauth.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.databaseauth.service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private CustomUserDetailsService userDetailsService;
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http
			.csrf(csrf -> csrf.disable())
			.authorizeHttpRequests(auth -> auth
					.requestMatchers("/api/auth/signup", "/api/auth/login").permitAll()
					.requestMatchers("/api/auth/user/**").hasRole("USER")
					.requestMatchers("/api/auth/admin/**").hasRole("ADMIN")
					.anyRequest().authenticated()
			)
			.httpBasic(Customizer.withDefaults()); // Basic Auth: Spring Security 6+ style
		
		return http.build();
			
	}
	
//	@Bean
//	public AuthenticationManager authManager(HttpSecurity http, PasswordEncoder passwordEncoder) throws Exception {
//		return http.getSharedObject(AuthenticationManagerBuilder.class)
//					.userDetailsService(userDetailsService)
//					.passwordEncoder(passwordEncoder)
//					.and()
//					.build();
//	} 
// In modren Spring Security .and() is removed

// Correction
// Approach 1: Bean-Based Approach(Recommended)
	
	// Step-1: Define the AuthenticationProvider
//	@Bean
//	public DaoAuthenticationProvider authenticationProvider(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
//		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);  // Constructor DaoAuthenticationProvider() takes UserDetailsSevice as argument
//		authProvider.setPasswordEncoder(passwordEncoder);
//		
//		return authProvider;
//	}
//	
//	// Step-2: Export the AuthenticationManager bean (if you need to inject it elsewhere) 
//	@Bean
//	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
//		return authConfig.getAuthenticationManager();
//	}

	
// Approach 2: Manual Manager Approach (ProviderManager)
	@Bean
	public AuthenticationManager authManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
		// Manually create the provider
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);
		authProvider.setPasswordEncoder(passwordEncoder);
		
		// Return the ProviderManager directly
		return new ProviderManager(authProvider);
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
