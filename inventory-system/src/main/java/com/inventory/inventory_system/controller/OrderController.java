package com.inventory.inventory_system.controller;

import com.inventory.inventory_system.request.OrderRequest;
import com.inventory.inventory_system.request.OrderSearchRequest;
import com.inventory.inventory_system.response.OrderResponse;
import com.inventory.inventory_system.response.OrderSearchResponseDto;
import com.inventory.inventory_system.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order")
public class OrderController {
    @Autowired
    private OrderService orderService;


    @PostMapping("/placeorder")
    public ResponseEntity<String> createOrder(@RequestBody OrderRequest orderRequest)
    {
        return ResponseEntity.ok(orderService.placeOrder(orderRequest));
    }

    @GetMapping("/vieworders/{userId}")
    public ResponseEntity<List<OrderResponse>> viewOrders(@PathVariable Long userId)
    {
        return ResponseEntity.ok(orderService.viewOrders(userId));
    }

    @PutMapping("/updateOrders/{orderId}/{status}")
    public ResponseEntity<String> viewOrders(@PathVariable Long orderId,@PathVariable String status)
    {
        return ResponseEntity.ok(orderService.updtateStatus(orderId,status));
    }

    @PutMapping("/cancel/{orderId}")
    public ResponseEntity<String> cancelOrder(@PathVariable Long orderId)
    {
        return ResponseEntity.ok(orderService.cancelOrder(orderId));
    }

     @PostMapping("/searchorders")
    public ResponseEntity<OrderSearchResponseDto> searchOrders(@RequestBody OrderSearchRequest orderSearchRequest)
     {
             return ResponseEntity.ok(orderService.searchOrders(orderSearchRequest));
     }
}
