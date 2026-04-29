package com.ecommerce.orderservice.dto;

import com.ecommerce.orderservice.entity.Orders;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class OrderItemDTO {

    private Long id;

    private Long productId;

    private Integer quantity;

    private Orders orders;
}
