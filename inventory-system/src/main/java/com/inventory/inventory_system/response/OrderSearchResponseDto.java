package com.inventory.inventory_system.response;

import org.springframework.data.domain.Page;

import java.util.List;

public class OrderSearchResponseDto {

    private Page<OrderSearchResponse> orderSearchResponses;

    private Double totalAmount;

    public Page<OrderSearchResponse> getOrderSearchResponses() {
        return orderSearchResponses;
    }

    public void setOrderSearchResponses(Page<OrderSearchResponse> orderSearchResponses) {
        this.orderSearchResponses = orderSearchResponses;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

}
