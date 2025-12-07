package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.security.JwtAuthentication;

@Configuration
public class SecurityConfig {
	@Autowired
	JwtAuthentication authenticationFilter;
	
	@Autowired
	AuthenticationProvider authenticationProvider;
	
	@Autowired
	AuthEntryPoint authEntryPoint;
	
	private final String[] WHITE_LIST_URL = {"/login", "/error"};
	
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
		
		httpSecurity.csrf(csrf -> csrf.disable())
			.sessionManagement(sessionConfig -> sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.authorizeHttpRequests(http -> http.requestMatchers(WHITE_LIST_URL).permitAll()
					.requestMatchers("/api/**").hasAuthority("ADMIN")
				.anyRequest().authenticated())
			.authenticationProvider(authenticationProvider)
			.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class)
			.exceptionHandling(exp -> exp.authenticationEntryPoint(authEntryPoint));
		
		return httpSecurity.build();
	}
	
}
 