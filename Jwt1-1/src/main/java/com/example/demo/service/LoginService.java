package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.model.LoginRequest;
import com.example.demo.model.LoginResponse;
import com.example.demo.repo.UserRepo;
import com.example.demo.util.JwtUtil;

@Service
public class LoginService {

	@Autowired
	UserDetailsService userDetailsService;
	
	@Autowired
	AuthenticationProvider authenticationProvider;
	
	@Autowired 
	JwtUtil jwtUtil;
	
	public ResponseEntity<Object> login(LoginRequest loginRequest){
		try {
			UserDetails userDb = userDetailsService.loadUserByUsername(loginRequest.getUsername());
			
			UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword());
			authenticationProvider.authenticate(authToken);
			
			String token = jwtUtil.generateToken(userDb);
			
			return ResponseEntity.ok(new LoginResponse(token));
			
			
		}
		catch (UsernameNotFoundException e) {
			return ResponseEntity.status(404).body("Username not found");
		}
	}
}
