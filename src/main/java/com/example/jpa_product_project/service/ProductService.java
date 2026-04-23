package com.example.jpa_product_project.service;

import com.example.jpa_product_project.dto.ProductDTO;
import com.example.jpa_product_project.entity.Category;
import com.example.jpa_product_project.entity.Product;
import com.example.jpa_product_project.exception.ResourceNotFoundException;
import com.example.jpa_product_project.repository.CategoryRepository;
import com.example.jpa_product_project.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional //will rollback if any product not successfully saved
    //properties added in app properties file to allow batch insert
    public ResponseEntity<List<Product>> saveAllProducts(List<Product> products) {
      List<Product> allProducts = productRepository.saveAll(products);

      //below can be used in the event that the request uused only an id instead of Category Object
     /*
      allProducts.stream().forEach(product -> {
                  Product updatedProduct = new Product();
                  Category categoryPlaceholder = categoryRepository.getReferenceById(product.getCategory().getId());
                  updatedProduct.setName(product.getName());
                  updatedProduct.setPrice(product.getPrice());
                  updatedProduct.setCategory(categoryPlaceholder);
              });
      */
      return new ResponseEntity<>(products, HttpStatus.CREATED );
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> findByCategoryName(String category) {
        return productRepository.findByCategoryNameIgnoreCase(category);
    }

    public Page<ProductDTO> searchByCategoryName(String category, Pageable pageable) {
        Page<Product> result = productRepository.searchByCategoryName(category, pageable);
        if(result.isEmpty()) {
            throw new ResourceNotFoundException("No products found for category: " + category);
        }

        //,map will transform each product entity in list to product DTO
        return result.map(this::convertToProductDTO);
    }

    private ProductDTO convertToProductDTO(Product p) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(p.getId());
        productDTO.setName(p.getName());
        productDTO.setPrice(p.getPrice());
        productDTO.setCategoryName(p.getCategory().getName());

        return productDTO;
    }

}
