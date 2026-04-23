package com.example.jpa_product_project.controller;

import com.example.jpa_product_project.entity.Category;
import com.example.jpa_product_project.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category/api")
@RequiredArgsConstructor
public class CategoryController {

    private  final CategoryService categoryService;

    @PostMapping("/save")
    public void saveAllCategories(@RequestBody List<Category> categories){
        categoryService.saveAllCategories(categories);
    }

    @GetMapping("/getAll")
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }
}
