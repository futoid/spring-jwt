package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repo.RoleRepo;
import com.example.demo.repo.UserRepo;

@Component
public class AppStarter implements ApplicationRunner {

	@Autowired
	RoleRepo roleRepo;
	
	@Autowired
	UserRepo userRepo;
	
	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		Role role1 = new Role();
		role1.setRoleName("ADMIN");
		Role role2 = new Role();
		role2.setRoleName("USER");
		
		Role srole1 = roleRepo.save(role1);
		Role srole2 = roleRepo.save(role2);
		
		User user1 = new User();
		user1.setUsername("dead@a.com");
		user1.setPassword("123");
		user1.setRole(srole2);
		
		User user2 = new User();
		user2.setUsername("bat@a.com");
		user2.setPassword("456");
		user2.setRole(srole1);
		
		User user3 = new User();
		user3.setUsername("zia@a.com");
		user3.setPassword("123");
		user3.setRole(srole1);
		
		userRepo.save(user1);
		userRepo.save(user2);
		userRepo.save(user3);
		
		
	}

}
