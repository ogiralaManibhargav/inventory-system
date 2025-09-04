package com.inventory.inventory_system.response;

import com.inventory.inventory_system.entity.OrderItem;
import com.inventory.inventory_system.entity.OrderStatus;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class OrderSearchResponse {

    private Long orderId;           // internal primary key
    private UUID orderNumber;       // public identifier
    private Long userId;            // who placed the order
    private String userName;        // optional, but helpful in reports
    private LocalDate orderDate;

    private OrderStatus status;

    private List<OrderItemsResponse> orderItemList;

    // Pagination info (optional, but useful if returning a page of results)


    public OrderSearchResponse() {
    }

    //
public OrderSearchResponse(Long orderId, UUID orderNumber, Long userId,
                           String userName, LocalDateTime orderDate, OrderStatus status) {
    this.orderId = orderId;
    this.orderNumber = orderNumber;
    this.userId = userId;
    this.userName = userName;
    this.orderDate = orderDate.toLocalDate(); // keep only date for response
    this.status = status;
}


    public OrderSearchResponse(Long orderId, UUID orderNumber, Long userId,
                               String userName, LocalDateTime orderDate ) {
        this.orderId = orderId;
        this.orderNumber = orderNumber;
        this.userId = userId;
        this.userName = userName;
        this.orderDate = orderDate.toLocalDate(); // keep only date for response

    }


    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public UUID getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(UUID orderNumber) {
        this.orderNumber = orderNumber;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<OrderItemsResponse> getOrderItemList() {
        return orderItemList;
    }

    public void setOrderItemList(List<OrderItemsResponse> orderItemList) {
        this.orderItemList = orderItemList;
    }
}

