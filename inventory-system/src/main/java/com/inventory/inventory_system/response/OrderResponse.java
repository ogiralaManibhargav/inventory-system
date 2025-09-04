package com.inventory.inventory_system.response;

import com.inventory.inventory_system.entity.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;

public class OrderResponse {

    private LocalDateTime orderDate;
    private OrderStatus status;

    private Long orderId;

    private List<OrderItemsResponse> orderItemsResponseList;

    public OrderResponse() {
    }

    public OrderResponse(Long orderId, LocalDateTime orderDate, OrderStatus status, List<OrderItemsResponse> orderItemsResponseList) {
        this.orderDate = orderDate;
        this.status = status;
        this.orderId = orderId;
        this.orderItemsResponseList = orderItemsResponseList;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<OrderItemsResponse> getOrderItemsResponseList() {
        return orderItemsResponseList;
    }

    public void setOrderItemsResponseList(List<OrderItemsResponse> orderItemsResponseList) {
        this.orderItemsResponseList = orderItemsResponseList;
    }
}





