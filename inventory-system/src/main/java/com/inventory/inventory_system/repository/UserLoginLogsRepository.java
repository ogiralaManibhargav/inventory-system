package com.inventory.inventory_system.repository;

import java.util.Optional;

import com.inventory.inventory_system.entity.UserLoginLogs;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserLoginLogsRepository extends JpaRepository<UserLoginLogs, Long> {
	
	public Optional<UserLoginLogs> findByUserName(String userName);
}
