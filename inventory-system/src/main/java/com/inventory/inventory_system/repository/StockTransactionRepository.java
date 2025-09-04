package com.inventory.inventory_system.repository;

import com.inventory.inventory_system.entity.Role;
import com.inventory.inventory_system.entity.StockTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockTransactionRepository extends JpaRepository<StockTransaction, Long> {
}
