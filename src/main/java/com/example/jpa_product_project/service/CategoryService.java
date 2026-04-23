package com.example.jpa_product_project.service;

import com.example.jpa_product_project.entity.Category;
import com.example.jpa_product_project.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {
     private final CategoryRepository categoryRepository;

     @Transactional
     public void saveAllCategories(List<Category> categories){
         categoryRepository.saveAll(categories);
     }

     public List<Category> getAllCategories() {
         return categoryRepository.findAll()
                 .stream()
                 .sorted(Comparator.comparing(Category::getId)) //to sort in asc order
                 .collect(Collectors.toList());
     }

}
