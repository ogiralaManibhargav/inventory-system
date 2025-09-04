package com.inventory.inventory_system.repository;

import com.inventory.inventory_system.entity.Order;
import com.inventory.inventory_system.entity.OrderItem;
import com.inventory.inventory_system.response.OrderItemsResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {

    @Query("SELECT SUM(oi.quantity * oi.price) " +
            "FROM OrderItem oi " +
            "WHERE oi.orderId IN :orderIds")
    Double findTotalAmountByOrderIds(@Param("orderIds") List<Long> orderIds);

    List<OrderItem> findByOrderId(Long orderId);

    @Query("SELECT new com.inventory.inventory_system.response.OrderItemsResponse(" +
            "o.orderId, oi.price, p.productName, p.productDescription, " +
            "p.productIngredients, p.productReviews, oi.quantity) " +
            "FROM Order o " +
            "INNER JOIN OrderItem oi ON o.orderId = oi.orderId " +
            "INNER JOIN Product p ON oi.productId = p.productId " +
            "WHERE o.orderId IN :orderIds")
    List<OrderItemsResponse> findOrderItemsWithProductByOrderIds(@Param("orderIds") List<Long> orderIds);


}
