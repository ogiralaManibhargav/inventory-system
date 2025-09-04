package com.inventory.inventory_system.serviceImpl;

import com.inventory.inventory_system.entity.Category;
import com.inventory.inventory_system.repository.CategoryRepository;
import com.inventory.inventory_system.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category save(Category category) {



        return categoryRepository.save(category);
    }
}
