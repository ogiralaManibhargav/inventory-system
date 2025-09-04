package com.inventory.inventory_system.repository;

import com.inventory.inventory_system.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    Product findByProductId(Long productId);


}
