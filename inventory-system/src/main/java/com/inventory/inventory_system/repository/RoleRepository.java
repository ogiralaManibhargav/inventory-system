package com.inventory.inventory_system.repository;

import java.util.Optional;

import com.inventory.inventory_system.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;



public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
