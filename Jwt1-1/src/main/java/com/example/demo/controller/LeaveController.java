package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.LeaveRequest;
import com.example.demo.service.LeaveService;
import com.example.demo.util.JwtUtil;

@RestController
@RequestMapping("/leave")
public class LeaveController {
	
	@Autowired
	JwtUtil jwtUtil;

	@Autowired
	LeaveService leaveService;
	
	@PostMapping("/user")
	public ResponseEntity<Object> addLeaveRequest(@RequestHeader("Authorization") String authHeader, @RequestBody LeaveRequest leaveRequest){
		String token = authHeader.substring(7);
		String username = jwtUtil.extractUsername(token);
		
		return leaveService.addLeaveRequest(username, leaveRequest);
	}
	
	@PutMapping("/comment")
	public ResponseEntity<Object> updateComment(@RequestHeader("Authorization") String authHeader, @RequestParam int leaveId, @RequestParam String comment){
		String token = authHeader.substring(7);
		String username = jwtUtil.extractUsername(token);
		return leaveService.updateComment(username, leaveId, comment);
	}
	
	@GetMapping("/user")
	public ResponseEntity<Object> getUsers(@RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		String username = jwtUtil.extractUsername(token);
		return leaveService.getUsers(username);
	}
	
	@PutMapping("/status")
	public ResponseEntity<Object> updateLeaveStatus(@RequestHeader("Authorization") String authHeader, @RequestParam int leaveId, @RequestParam String status){
		String token = authHeader.substring(7);
		String username = jwtUtil.extractUsername(token);
		return leaveService.updateLeaveStatus(username, leaveId, status);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Object> deleteLeave(@RequestHeader("Authorization") String authHeader, @PathVariable int id){
		String token = authHeader.substring(7);
		String username = jwtUtil.extractUsername(token);
		return leaveService.deleteLeave(username, id);
	}
	
	@GetMapping("/days")
	public ResponseEntity<Object> getLeaveByNoOfDays(@RequestHeader("Authorization") String authHeader, @RequestParam int noOfDays){
		String token = authHeader.substring(7);
		String username = jwtUtil.extractUsername(token);
		return leaveService.getLeaveByNoOfDays(username, noOfDays);
	}
}
