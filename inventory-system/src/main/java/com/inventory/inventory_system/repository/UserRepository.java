package com.inventory.inventory_system.repository;

import java.util.Optional;

import com.inventory.inventory_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;



public interface UserRepository extends JpaRepository<User, Long> {
	
	public Optional<User> findByUserName(String userName);


    Optional<User> findByUserNameOrEmail(String usernameOrEmail, String usernameOrEmail1);

    Optional<User> findByEmail(String username);




}
