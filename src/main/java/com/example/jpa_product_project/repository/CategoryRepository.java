package com.example.jpa_product_project.repository;

import com.example.jpa_product_project.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
