package com.ecommerce.orderservice.service;

import com.ecommerce.orderservice.client.InventoryFeignClient;
import com.ecommerce.orderservice.dto.OrdersDTO;
import com.ecommerce.orderservice.dto.ProductDTO;
import com.ecommerce.orderservice.entity.OrderItem;
import com.ecommerce.orderservice.entity.Orders;
import com.ecommerce.orderservice.entity.status.OrderStatus;
import com.ecommerce.orderservice.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderrepository;
    private final ModelMapper modelMapper;
    private final InventoryFeignClient inventoryfeignclient;

    public List<OrdersDTO> getAllOrders(){
        List<Orders> orders = orderrepository.findAll();
        return orders.stream()
                .map(order -> modelMapper
                        .map(order, OrdersDTO.class))
                .collect(Collectors.toList());
    }

    public OrdersDTO getOrderById(Long orderId){
        Orders orders = orderrepository.findById(orderId).orElseThrow();
        return modelMapper.map(orders, OrdersDTO.class);
    }

    @Transactional
//    @Retry(name = "inventoryretry",
//            fallbackMethod = "createOrderFallback")
    @CircuitBreaker(name = "inventoryCircuitBreaker", fallbackMethod = "createOrderFallback")
    public OrdersDTO createOrder(OrdersDTO ordersdto){
        log.error("retrying connecting =================================");
        Double totalprice =
                inventoryfeignclient.reduceStock(ordersdto);
        Orders orders = modelMapper.map(ordersdto, Orders.class);
        for(OrderItem orderitem : orders.getOrderItemList()){
            orderitem.setOrders(orders);
        }
        orders.setPrice(totalprice);
        orders.setOrderStatus(OrderStatus.CONFIRMED);
        Orders saveorder = orderrepository.save(orders);
        return modelMapper.map(saveorder, OrdersDTO.class);
    }

    public OrdersDTO createOrderFallback(
            OrdersDTO ordersdto,
            Throwable throwable){
        log.error(
                "Fallback occurred due to : {}",
                throwable.getMessage());
        return ordersdto;
    }

}
