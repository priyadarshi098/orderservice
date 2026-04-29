package com.ecommerce.orderservice.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class ProductDTO {

    private Long productId;

    private String title;

    private Double price;

    private Integer stock;
}
