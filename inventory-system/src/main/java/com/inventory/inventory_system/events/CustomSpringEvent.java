package com.inventory.inventory_system.events;

import com.inventory.inventory_system.entity.Order;
import com.inventory.inventory_system.entity.OrderItem;
import org.springframework.context.ApplicationEvent;

import java.util.List;

public class CustomSpringEvent extends ApplicationEvent {

    private List<OrderItem> OrderItem;
    public CustomSpringEvent(Object source, List<OrderItem> OrderItem) {
        super(source);
        this.OrderItem =OrderItem;
    }

    public List<com.inventory.inventory_system.entity.OrderItem> getOrderItem() {
        return OrderItem;
    }
}
