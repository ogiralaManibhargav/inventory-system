package com.inventory.inventory_system.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.inventory.inventory_system.entity.OrderStatus;

import java.time.LocalDate;
import java.util.UUID;

public class OrderSearchRequest {

    private Long orderId;
    private UUID orderNumber;
    private Long userId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @JsonSetter(nulls = Nulls.SKIP)
    private OrderStatus status;

    private int page;
    private String sortBy;

    private String sortDirection;
    private int limit;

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

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.isEmpty()) {
            this.status = null;
        } else {
            this.status = OrderStatus.valueOf(status);
        }
    }
    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public String getSortBy() {
        if (sortBy == null || sortBy.trim().isEmpty()) {
            return "orderDate";   // fallback default column
        }

        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortDirection() {
        if(sortDirection==null|| sortDirection.isEmpty())
            return "DESC";
        return sortDirection;
    }

    public void setSortDirection(String sortDirection) {
        this.sortDirection = sortDirection;
    }

    public int getLimit() {
        if(limit==0)
            return 5;
        return limit;
    }



    public void setLimit(int limit) {
        this.limit = limit;
    }
}
