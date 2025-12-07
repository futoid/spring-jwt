package com.example.demo.service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.model.Leave;
import com.example.demo.model.LeaveRequest;
import com.example.demo.model.Role;
import com.example.demo.model.Status;
import com.example.demo.model.User;
import com.example.demo.repo.LeaveRepo;
import com.example.demo.repo.UserRepo;

@Service
public class LeaveService {

	@Autowired
	LeaveRepo leaveRepo;
	
	@Autowired
	UserRepo userRepo;
	
	public ResponseEntity<Object> addLeaveRequest(String username, LeaveRequest leaveRequest){
		try {
			Optional<User> userOptn = getUserFromUsername(username);
			if(userOptn.isEmpty()) {
				//check 1
				return ResponseEntity.status(404).body("User not found : Leave Service");
			}
			
			User userDb = userOptn.get();
			Role role = userDb.getRole();
			
			if(!role.getRoleName().equals("USER")) {
				return ResponseEntity.status(401).body("Unauthorized : Leave Service");
			}
			
			Leave leave = new Leave();
			leave.setAppliedOn(leaveRequest.getAppliedOn());
			leave.setCategory(leaveRequest.getCategory());
			leave.setDescription(leaveRequest.getDescription());
			leave.setNoOfDays(leaveRequest.getNoOfDays());
			leave.setStatus(Status.PENDING);
			leave.setUser(userDb);
			Leave savedLeave = leaveRepo.save(leave);
			
			return ResponseEntity.status(201).body(savedLeave);
		}
		
		catch(Exception e) {
			return ResponseEntity.status(500).body("Error in server: " + e.getMessage());
		}
	}
	
	public ResponseEntity<Object> updateComment(String username, int leaveId,  String comment){
		try {
			Optional<User> userOptn = getUserFromUsername(username);
			if(userOptn.isEmpty()) {
				//check 1
				return ResponseEntity.status(404).body("User not found : Leave Service");
			}
			
			User userDb = userOptn.get();
			Role role = userDb.getRole();
			
			if(!role.getRoleName().equals("USER")) {
				return ResponseEntity.status(401).body("Unauthorized : Leave Service");
			}
			
			Optional<Leave> leaveOptn = leaveRepo.findById(leaveId);
			if(leaveOptn.isEmpty()) {
				return ResponseEntity.status(404).body("The leave doesn't exist : Leave Service");
			}
			
			Leave leaveDb = leaveOptn.get();
			User user = leaveDb.getUser();
			if(!userDb.getUsername().equals(user.getUsername())) {
				return ResponseEntity.status(401).body("You are not owner of this leave : Leave Serivce");
			}
			
			leaveDb.setDescription(comment);
			Leave savedLeave = leaveRepo.save(leaveDb);
			
			return ResponseEntity.ok(savedLeave);
			
		}
		
		catch(Exception e) {
			return ResponseEntity.status(500).body("Error in server: " + e.getMessage());
		}
	}
	
	public ResponseEntity<Object> getUsers(String username){
		try {
			Optional<User> userOptn = getUserFromUsername(username);
			if(userOptn.isEmpty()) {
				//check 1
				return ResponseEntity.status(404).body("User not found : Leave Service");
			}
			
			User userDb = userOptn.get();
			Role role = userDb.getRole();
			
			if(role.getRoleName().equals("ADMIN")) {
				return ResponseEntity.ok(leaveRepo.findAll());
			}
			else if(role.getRoleName().equals("USER")) {
				return ResponseEntity.ok(leaveRepo.findByUser(userDb));
			}
			else {
				return ResponseEntity.status(401).body("Unauthorized : Leave Service");
			}
			
		}
		
		catch(Exception e) {
			return ResponseEntity.status(500).body("Error in server: " + e.getMessage());
		}
	}
	
	public ResponseEntity<Object> updateLeaveStatus(String username, int leaveId,  String status){
		try {
			Optional<User> userOptn = getUserFromUsername(username);
			if(userOptn.isEmpty()) {
				//check 1
				return ResponseEntity.status(404).body("User not found : Leave Service");
			}
			
			User userDb = userOptn.get();
			Role role = userDb.getRole();
			
			if(!role.getRoleName().equals("ADMIN")) {
				return ResponseEntity.status(401).body("Unauthorized : Leave Service");
			}
			
			Optional<Leave> leaveOptn = leaveRepo.findById(leaveId);
			if(leaveOptn.isEmpty()) {
				return ResponseEntity.status(404).body("The leave doesn't exist : Leave Service");
			}
			
			Leave leaveDb = leaveOptn.get();
			if(!(status.toUpperCase().equals("REJECTED") || status.toUpperCase().equals("APPROVED"))) {
				return ResponseEntity.status(401).body("Invalid Status : Leave Service");
			}
			leaveDb.setStatus(Status.valueOf(status.toUpperCase()));
			leaveRepo.save(leaveDb);
			return ResponseEntity.ok("Leave status updated to: " + status.toUpperCase());
		}
		
		catch(Exception e) {
			return ResponseEntity.status(500).body("Error in server: " + e.getMessage());
		}
	}
	
	public ResponseEntity<Object> deleteLeave(String username, int id){
		try {
			Optional<User> userOptn = getUserFromUsername(username);
			if(userOptn.isEmpty()) {
				//check 1
				return ResponseEntity.status(404).body("User not found : Leave Service");
			}
			
			User userDb = userOptn.get();
			Role role = userDb.getRole();
			
			if(!role.getRoleName().equals("ADMIN")) {
				return ResponseEntity.status(401).body("Unauthorized : Leave Service");
			}
			Optional<Leave> leaveOptn = leaveRepo.findById(id);
			if(leaveOptn.isEmpty()) {
				return ResponseEntity.status(404).body("The leave doesn't exist : Leave Service");
			}
			
			Leave leaveDb = leaveOptn.get();
			leaveRepo.delete(leaveDb);
			
			return ResponseEntity.ok("Leave successfully deleted");
		}
		
		catch(Exception e) {
			return ResponseEntity.status(500).body("Error in server: " + e.getMessage());
		}
	}
	
	public ResponseEntity<Object> getLeaveByNoOfDays(String username, int noOfDays){
		try {
			Optional<User> userOptn = getUserFromUsername(username);
			if(userOptn.isEmpty()) {
				//check 1
				return ResponseEntity.status(404).body("User not found : Leave Service");
			}
			
			User userDb = userOptn.get();
			Role role = userDb.getRole();
			
			if(!role.getRoleName().equals("ADMIN")) {
				return ResponseEntity.status(401).body("Unauthorized : Leave Service");
			}
		
			List<Leave> leavesC = leaveRepo.findByNoOfDaysGreaterThan(noOfDays);
			Set<String> usernames = new HashSet<>();
			
			for(Leave a : leavesC) {
				usernames.add(a.getUser().getUsername());
			}
			
			return ResponseEntity.ok(usernames);
			
			
		}
		
		catch(Exception e) {
			return ResponseEntity.status(500).body("Error in server: " + e.getMessage());
		}
	}
	
	public Optional<User> getUserFromUsername(String username) {
		return userRepo.findByUsername(username);
	}
	
}
