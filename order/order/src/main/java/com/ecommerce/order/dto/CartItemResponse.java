package com.ecommerce.order.dto;


import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemResponse {

    private String productName ;
    private Long quantity ;
    private BigDecimal price ;
}
