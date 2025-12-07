package com.example.demo.util;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Set;

import javax.crypto.SecretKey;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.example.demo.model.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	public final static String secretkey = "ThisIsASecretKeyThisIsASecretKeyThisIsASecretKey";
	public final static long Expiration = 24 * 60 * 60 * 1000l;
	
	//decode
	public Claims extractAllClaims(String token) {
		return Jwts.parser()
				.verifyWith(getKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
		
//		return Jwts.parser().setSigningKey(secretkey).build().parseClaimsJwt(token).getBody();
	}
	
	public String extactUserName(String token) {
		return extractAllClaims(token).getSubject();
	}
	
	public Date extractExpiration(String token) {
		return extractAllClaims(token).getExpiration();
	}
	
	//encode/generate
	private SecretKey getKey() {
		return Keys.hmacShaKeyFor(secretkey.getBytes(StandardCharsets.UTF_16));
	}
	
	public String generateToken(UserDetails user) {
		return Jwts.builder()
				.subject(user.getUsername())
				.issuedAt(new Date())
				.expiration(new Date(new Date().getTime() + Expiration))
				.signWith(getKey())
				.compact();
		
//		return Jwts.builder()
//				.signWith(SignatureAlgorithm.HS256, secretkey)
//				.addClaims(new HashMap<>())
//				.setSubject(user.getUsername())
//				.setIssuedAt(new Date(System.currentTimeMillis()))
//				.setExpiration(new Date(System.currentTimeMillis() + Expiration))
//				.compact()
//				;
	}
	
	//validation
	public boolean validateToken(String token, UserDetails user) {
		String username = extactUserName(token);
		Date expiryDate = extractExpiration(token);
		
		return (username.equals(user.getUsername()) && expiryDate.after(new Date(System.currentTimeMillis())));
	}
	
	
//	public static void main(String[] args) {
//		UserDetails user= new org.springframework.security.core.userdetails.User("dead@a.com", "123", Set.of(new SimpleGrantedAuthority("ADMIN")));
//		JwtUtil jwtUtil = new JwtUtil();
////		String token = jwtUtil.generateToken(user);
//		String token = "eyJhbGciOiJIUzUxMiJ8.eyJzdWIiOiJkZWFkQGEuY29tIiwiaWF0IjoxNzY0OTQ5NTAyLCJleHAiOjE3NjUwMzU5MDJ9.26AGZqvzU_cjWZIshamy04ecMyfJXEYPn6YJJFLKmrP4KSgOuPX8OB4PazBBRn1nBv692d88yU57dAZr78jzGA";
//		System.out.println(token);
//		System.out.println("username ->" + jwtUtil.extactUserName(token));
//		System.out.println("expiration ->" + jwtUtil.extractExpiration(token));
//		System.out.println("is valid ->" + jwtUtil.validateToken(token, user));
//	}
}
