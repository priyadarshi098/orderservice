package com.ecommerce.orderservice.client;

import com.ecommerce.orderservice.dto.OrdersDTO;
import com.ecommerce.orderservice.dto.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name="inventoryservice", path="/products")
public interface InventoryFeignClient {

    @GetMapping("/myp")
    public String helloOrders();

    @GetMapping
    public List<ProductDTO> getAllProduct();

    @PutMapping("/reducestock")
    public Double reduceStock(@RequestBody OrdersDTO ordersdto);
}
