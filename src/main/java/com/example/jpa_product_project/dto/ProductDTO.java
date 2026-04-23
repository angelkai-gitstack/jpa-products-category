package com.example.jpa_product_project.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {

    private Long id;
    private  String name;
    private Double price;
    private String categoryName;
}
