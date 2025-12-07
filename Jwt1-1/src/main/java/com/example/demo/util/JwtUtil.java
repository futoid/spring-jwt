package com.example.demo.util;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.example.demo.model.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private final static String secretKey = "ThisIsASecretKeyThisIsASecretKeyThisIsASecretKey";
	private final static Long expirationTime = 24 * 60 * 60 * 1000l;
	
	private SecretKey getKey() {
		return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_16));
	}
	
	//generate
	public String generateToken(UserDetails user) {
		return  Jwts.builder()
				.subject(user.getUsername())
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + expirationTime))
				.signWith(getKey())
				.compact();
	}
	
	
	//extract
	
	public Claims extractAllClaims(String token) {
		return Jwts.parser()
				.verifyWith(getKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	
	public String extractUsername(String token) {
		return extractAllClaims(token).getSubject();
	}
	
	
	public Date extarctExpiration(String token) {
		return extractAllClaims(token).getExpiration();
	}
	
	//validate token
	public boolean validateToken(String token, UserDetails user) {
		
		String username = extractUsername(token);
		Date expiry = extarctExpiration(token);
		
		return (username.equals(user.getUsername()) && expiry.after(new Date(System.currentTimeMillis())));
	}
	
	
//	public static void main(String[] args) {
//		UserDetails user = new User(1,"futoid","123",null);
//		JwtUtil jwtUtil = new JwtUtil();
//		
//		String token = jwtUtil.generateToken(user);
//		
//		System.out.println(token);
//		System.out.println("username -> " + jwtUtil.extractUsername(token));
//		System.out.println("expiration -> " + jwtUtil.extarctExpiration(token));
//		
//		
//	}
	
}
