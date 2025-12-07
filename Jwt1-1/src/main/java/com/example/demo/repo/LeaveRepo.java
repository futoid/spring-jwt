package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Leave;
import com.example.demo.model.User;

import java.util.List;


public interface LeaveRepo extends JpaRepository<Leave, Integer> {
	List<Leave> findByUser(User user);
	List<Leave> findByNoOfDaysGreaterThan(int noOfDays);
}
