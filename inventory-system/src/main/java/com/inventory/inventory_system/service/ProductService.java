package com.inventory.inventory_system.service;

import com.inventory.inventory_system.entity.Product;

public interface ProductService {
    Product save(Product product);

    Product update(Product product);

    Product deleteproductbyId(Long id);

    Product findbyId(Long id);
}
