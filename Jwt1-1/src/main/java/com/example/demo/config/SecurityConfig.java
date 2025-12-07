package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.security.JwtAuth;

@Configuration
public class SecurityConfig {
	
	@Autowired
	AuthenticationProvider authenticationProvider;
	
	@Autowired 
	AuthEntryPoint authEntryPoint;
	
	@Autowired
	JwtAuth jwtAuth;
	
	private final static String WHITE_LIST_URL[] = {"/login", "/error", "/hello"};
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception{
		
		httpSecurity.csrf(c -> c.disable())
		.sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.authorizeHttpRequests(h ->
			h.requestMatchers(WHITE_LIST_URL).permitAll()
			.requestMatchers(HttpMethod.POST, "/leave/user").hasAuthority("USER")
			.requestMatchers(HttpMethod.GET, "/leave/user").hasAnyAuthority("USER", "ADMIN")
			.requestMatchers(HttpMethod.PUT, "/leave/comment").hasAuthority("USER")
			.requestMatchers(HttpMethod.PUT, "/leave/status").hasAuthority("ADMIN")
			.requestMatchers(HttpMethod.DELETE, "/leave/{id}").hasAuthority("ADMIN")
			.requestMatchers(HttpMethod.GET, "/leave/days").hasAuthority("ADMIN")
			.anyRequest().authenticated())
		.authenticationProvider(authenticationProvider)
		.addFilterBefore(jwtAuth, UsernamePasswordAuthenticationFilter.class)
		.exceptionHandling(ex -> ex.authenticationEntryPoint(authEntryPoint));
		
		return httpSecurity.build();
	}
}
