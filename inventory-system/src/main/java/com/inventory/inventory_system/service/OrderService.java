package com.inventory.inventory_system.service;

import com.inventory.inventory_system.request.OrderRequest;
import com.inventory.inventory_system.request.OrderSearchRequest;
import com.inventory.inventory_system.response.OrderResponse;
import com.inventory.inventory_system.response.OrderSearchResponseDto;

import java.util.List;

public interface OrderService {
    String placeOrder( OrderRequest orderRequest);


    List<OrderResponse> viewOrders(Long userId);

    String updtateStatus(Long orderId,String status);

    String cancelOrder(Long orderId);

    OrderSearchResponseDto searchOrders(OrderSearchRequest orderSearchRequest);
}
