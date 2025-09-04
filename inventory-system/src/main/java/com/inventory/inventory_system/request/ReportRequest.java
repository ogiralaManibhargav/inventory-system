package com.inventory.inventory_system.request;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.inventory.inventory_system.entity.OrderStatus;

import java.util.UUID;

public class ReportRequest {

    private Integer startYear;

    private Integer startMonth;

    private Integer day;


    private Integer endYear;

    private Integer endDay;
    private Integer endMonth;

    private UUID orderNumber;

    private type type;

    private Long userId;

    @JsonSetter(nulls = Nulls.SKIP)
    private OrderStatus status;

    public Integer getEndDay() {
        return endDay;
    }

    public void setEndDay(Integer endDay) {
        this.endDay = endDay;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Integer getStartYear() {
        return startYear;
    }

    public void setStartYear(Integer startYear) {
        this.startYear = startYear;
    }

    public Integer getStartMonth() {
        return startMonth;
    }

    public void setStartMonth(Integer startMonth) {
        this.startMonth = startMonth;
    }

    public Integer getDay() {
        return day;
    }

    public void setDay(Integer day) {
        this.day = day;
    }

    public Integer getEndYear() {
        return endYear;
    }

    public void setEndYear(Integer endYear) {
        this.endYear = endYear;
    }

    public Integer getEndMonth() {
        return endMonth;
    }

    public void setEndMonth(Integer endMonth) {
        this.endMonth = endMonth;
    }

    public UUID getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(UUID orderNumber) {
        this.orderNumber = orderNumber;
    }

    public com.inventory.inventory_system.request.type getType() {
        return type;
    }

    public void setType(com.inventory.inventory_system.request.type type) {
        this.type = type;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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
}
