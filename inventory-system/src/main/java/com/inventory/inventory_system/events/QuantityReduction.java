package com.inventory.inventory_system.events;

import com.inventory.inventory_system.entity.Order;
import com.inventory.inventory_system.entity.OrderItem;
import com.inventory.inventory_system.entity.Product;
import com.inventory.inventory_system.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Component
public class QuantityReduction implements ApplicationListener<CustomSpringEvent> {
    @Autowired
    private ProductRepository productRepository;
    @Override
    public void onApplicationEvent(CustomSpringEvent event) {

        System.out.println("Inside the the event Listener");

        List<OrderItem> orderItems  =  event.getOrderItem();

        for(OrderItem order:orderItems)
        {
            System.out.println("order" +order.getOrderId());
            Product byProductId = productRepository.findByProductId(order.getProductId());

            byProductId.setStockQuantity(byProductId.getStockQuantity()-order.getQuantity());
            productRepository.save(byProductId);
        }

    }
}
