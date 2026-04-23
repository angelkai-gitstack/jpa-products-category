package com.example.jpa_product_project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name = "products")
@Getter
@Setter
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Double price;

    private Integer stockQuantity;

    //relation with Category Entity
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false) //foreign key
    private Category category;

}
