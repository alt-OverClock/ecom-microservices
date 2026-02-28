package com.ecommerce.products.dto;

import lombok.Data;

import java.math.BigDecimal;


@Data
public class ProductResponse {

    private String id ;
    private String product_name ;
    private String description ;
    private BigDecimal price ;
    private Integer product_quantity ;
    private String imageURL ;
    private String category ;


}
