package com.inventory.inventory_system.controller;

import com.inventory.inventory_system.entity.Category;
import com.inventory.inventory_system.entity.Product;
import com.inventory.inventory_system.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;


    @PreAuthorize("hasAuthority('PRODUCT_CREATE')")
    @PostMapping("/createcategory")
    public ResponseEntity<Category> createProduct(@RequestBody Category category) {
        return ResponseEntity.ok(categoryService.save(category));
    }
}
