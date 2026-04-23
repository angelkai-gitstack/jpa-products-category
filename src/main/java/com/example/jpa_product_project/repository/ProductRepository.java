package com.example.jpa_product_project.repository;

import com.example.jpa_product_project.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    //below are automatically provided by spring jpa
    // save(obj)
    // saveAll(Iterable<S> entities)
    // findAll, findById, deleteById

    //derivedQuery enables joins. naming Convention: findBy<Object><FieldInObject>
    List<Product> findByCategoryNameIgnoreCase(String categoryName);

    //JPQL - similar to SQL  but here you query java class instead of DB
    //Note: the table here is the entity and must have the same letter case as the java entity name
    @Query("SELECT p FROM Product p where p.category.name = :catName")
    Page<Product> searchByCategoryName(@Param("catName") String catName, Pageable pageable);

}

