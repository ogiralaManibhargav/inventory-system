package com.inventory.inventory_system.controller;

import com.inventory.inventory_system.entity.Product;
import com.inventory.inventory_system.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/inventory")
public class InventoryController {
    @Autowired
    private ProductService productService;


    @PreAuthorize("hasAuthority('PRODUCT_CREATE')")
    @PostMapping("/createproduct")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.save(product));
    }

    @PreAuthorize("hasAuthority('PRODUCT_UPDATE')")
    @PostMapping("/updateproduct")
    public ResponseEntity<Product> updateProduct( @RequestBody Product product) {
        return ResponseEntity.ok(productService.update(product));
    }

    @PreAuthorize("hasAuthority('PRODUCT_DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.deleteproductbyId(id));
    }

    @PreAuthorize("hasAuthority('PRODUCT_VIEW')")
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.findbyId(id));
    }



}