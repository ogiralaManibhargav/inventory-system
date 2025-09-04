package com.inventory.inventory_system.serviceImpl;

import com.inventory.inventory_system.entity.Category;
import com.inventory.inventory_system.entity.Product;
import com.inventory.inventory_system.entity.StockTransaction;
import com.inventory.inventory_system.repository.CategoryRepository;
import com.inventory.inventory_system.repository.ProductRepository;
import com.inventory.inventory_system.repository.StockTransactionRepository;
import com.inventory.inventory_system.service.ProductService;
import com.inventory.inventory_system.utils.SecurityUtils;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.xml.crypto.Data;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository ;
    @Autowired
    private StockTransactionRepository stockTransactionRepository;

    @Override
    @Transactional
    public Product save(Product product) {
       Category category= categoryRepository.findById(product.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
      product.setIsActive(true);
          Product product1 =productRepository.save(product);
        StockTransaction stockTransaction = new StockTransaction();
        stockTransaction.setTransactionDate(LocalDateTime.now());
        stockTransaction.setProductId(product1.getProductId());
        stockTransaction.setQuantityChange(product.getStockQuantity());
        stockTransaction.setType("IN");
        stockTransaction.setCreatedBy(SecurityUtils.getCurrentUsername());
        stockTransaction.setReason("Quantity added of this product");

        stockTransactionRepository.save(stockTransaction);
        return product1;
    }

    @Override
    @Transactional
    public Product update(Product product) {
        Product existingProduct = productRepository.findById(product.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        int change = product.getStockQuantity() - existingProduct.getStockQuantity();
        String type = change > 0 ? "IN" : "OUT";

        product.setIsActive(true);
        Product updatedProduct = productRepository.save(product);

        StockTransaction stockTransaction = new StockTransaction();
        stockTransaction.setTransactionDate(LocalDateTime.now());
        stockTransaction.setProductId(updatedProduct.getProductId());
        stockTransaction.setQuantityChange(change);
        stockTransaction.setType(type);
        stockTransaction.setCreatedBy(SecurityUtils.getCurrentUsername());
        stockTransaction.setReason("Updated the product");

        stockTransactionRepository.save(stockTransaction);

        return updatedProduct;
    }

    @Override
    @Transactional
    public Product deleteproductbyId(Long id) {
        Optional<Product> byId = productRepository.findById(id);
        if(byId.isEmpty())
            throw new RuntimeException("Product not found");
        Product product = byId.get();
        product.setIsActive(false);
        StockTransaction stockTransaction = new StockTransaction();
        stockTransaction.setTransactionDate(LocalDateTime.now());
        stockTransaction.setProductId(byId.get().getProductId());
        stockTransaction.setQuantityChange(-product.getStockQuantity());
        stockTransaction.setType("OUT");
        stockTransaction.setCreatedBy(SecurityUtils.getCurrentUsername());
        stockTransaction.setReason("Deleted the product");
        stockTransactionRepository.save(stockTransaction);
        return productRepository.save(product);
    }

    @Override
    public Product findbyId(Long id) {
        Optional<Product> byId = productRepository.findById(id);
        if(byId.isEmpty())
            throw new RuntimeException("Product not found");
        return byId.get();
    }


}

