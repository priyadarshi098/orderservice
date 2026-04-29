package com.ecommerce.orderservice.dto;

import com.ecommerce.orderservice.entity.OrderItem;
import com.ecommerce.orderservice.entity.status.OrderStatus;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
public class OrdersDTO {

    private Long id;

    private OrderStatus orderStatus;

    private Double price;

    private List<OrderItem> orderItemList;
}
