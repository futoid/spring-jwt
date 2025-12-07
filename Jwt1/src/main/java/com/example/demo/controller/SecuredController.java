package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.util.JwtUtil;

@RestController
@RequestMapping("/api")
public class SecuredController {

	@Autowired
	JwtUtil jwtUtil;
	
	@GetMapping("/hello")
	public String sayHello(@RequestHeader("Authorization") String authHeader) {
		String token = authHeader.substring(7);
	
		return jwtUtil.extactUserName(token);
	}
}
