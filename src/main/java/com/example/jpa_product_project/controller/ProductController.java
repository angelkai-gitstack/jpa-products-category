package com.example.jpa_product_project.controller;

import com.example.jpa_product_project.dto.ProductDTO;
import com.example.jpa_product_project.exception.ResourceNotFoundException;
import com.example.jpa_product_project.service.ProductService;
import com.example.jpa_product_project.entity.Product;
import com.example.jpa_product_project.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository repository;
    private final ProductService service;

    @PostMapping("/save/single")
    public Product create(@RequestBody Product product) {
        return repository.save(product);
    }

    @PostMapping("/save/many")
    public ResponseEntity<List<Product>> createMultiProducts(@RequestBody List<Product> products) {
        return service.saveAllProducts(products);
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @GetMapping("/getProdByCategory")
    public List<Product> getProductsByCategory(@RequestParam String category) {
        return service.findByCategoryName(category);
    }

    @GetMapping("/searchByCategory")
    public Page<ProductDTO> searchByCategory(
            @RequestParam String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
            ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return service.searchByCategoryName(category, pageable);
    }


}

