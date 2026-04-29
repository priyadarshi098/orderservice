package com.ecommerce.orderservice.controller;

import com.ecommerce.orderservice.client.InventoryFeignClient;
import com.ecommerce.orderservice.dto.OrdersDTO;
import com.ecommerce.orderservice.dto.ProductDTO;
import com.ecommerce.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderservice;
    private final DiscoveryClient discoveryclient;
    private final RestClient restclient;
    private final InventoryFeignClient inventoryfeignclient;

    @GetMapping("/myp")
    public String getProducts(){
//        ServiceInstance inventory = discoveryclient
//                .getInstances("inventoryservice")
//                .getFirst();
//       return restclient
//                .get()
//                .uri(inventory.getUri()+"/myp")
//                .retrieve()
//                .body(String.class);
        return inventoryfeignclient.helloOrders();
    }

    @GetMapping
    public List<OrdersDTO> getAllOrders(){
        return orderservice.getAllOrders();
    }

    @GetMapping("/{id}")
    public OrdersDTO getOrderById(@PathVariable Long id){
        return orderservice.getOrderById(id);
    }

    @PostMapping("/createorder")
    public ResponseEntity<OrdersDTO> createOrder(
            @RequestBody OrdersDTO ordersdto){
        OrdersDTO ordersdtoresponse = orderservice.createOrder(ordersdto);
        return ResponseEntity.ok(ordersdtoresponse);
    }

    @GetMapping("/invent")
    public ResponseEntity<List<ProductDTO>> getAllProducts(){
        System.out.println("ooooooooooooooooooooooooooooooooooo");
        return ResponseEntity.ok(inventoryfeignclient.getAllProduct());
    }
}
