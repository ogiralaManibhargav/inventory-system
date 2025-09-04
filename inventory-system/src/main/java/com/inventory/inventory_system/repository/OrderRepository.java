package com.inventory.inventory_system.repository;

import com.inventory.inventory_system.entity.Order;
import com.inventory.inventory_system.entity.OrderStatus;
import com.inventory.inventory_system.response.OrderSearchResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order,Long>, JpaSpecificationExecutor<Order> {

    @Query(value = "select  sum(price) as totalperorder from order_item group by :orderId",nativeQuery = true)
    CharSequence totalAmountPerOrder(Long orderId);

    @Query("""
    SELECT ord.orderId, ord.orderDate, ord.status,
           oi.price, p.productName, p.productDescription,
           p.productIngredients, p.productReviews, oi.quantity
    FROM Order ord
    INNER JOIN OrderItem oi ON ord.orderId = oi.orderId
    INNER JOIN Product p ON oi.productId = p.productId
    WHERE ord.userId = :userId
    ORDER BY ord.orderDate DESC
""")
    List<Object[]> findOrdersAndProducts(Long userId);



    Optional<Order> findByorderIdAndStatus(Long orderId, OrderStatus orderStatus);

    @Query("SELECT new com.inventory.inventory_system.response.OrderSearchResponse(" +
            "o.orderId, o.orderNumber, u.id, u.userName, o.orderDate, o.status) " +
            "FROM Order o JOIN User u ON u.id = o.userId")
    Page<OrderSearchResponse> findAllOrders(Pageable pageable);
    @Query("""
    SELECT new com.inventory.inventory_system.response.OrderSearchResponse(
        o.orderId,
        o.orderNumber,
        u.id,
        u.userName,
        o.orderDate,
        o.status
    )
    FROM Order o
    JOIN User u ON u.id = o.userId
    WHERE (:orderId IS NULL OR o.orderId = :orderId)
      AND (:orderNumber IS NULL OR o.orderNumber = :orderNumber)
      AND (:userId IS NULL OR o.userId = :userId)
      AND (:startDate IS NULL OR CAST(o.orderDate AS date) >= :startDate)
      AND (:endDate IS NULL OR CAST(o.orderDate AS date) <= :endDate)
       AND (:status IS NULL OR o.status = :status)
""")
    Page<OrderSearchResponse> searchOrders(
            @Param("orderId") Long orderId,
            @Param("orderNumber") UUID orderNumber,
            @Param("userId") Long userId,
            @Param("startDate") java.sql.Date startDate,
            @Param("endDate") java.sql.Date endDate,
            @Param("status") OrderStatus status,
            Pageable paging
    );
   /* @Query("SELECT new com.inventory.inventory_system.response.OrderSearchResponse( " +
            "o.orderId, o.orderNumber, u.id, u.userName, o.orderDate, o.status) " +
            "FROM Order o JOIN User u ON u.id = o.userId " +
            "WHERE (:orderId IS NULL OR o.orderId = :orderId) " +
            "AND (:orderNumber IS NULL OR o.orderNumber = :orderNumber) " +
            "AND (:userId IS NULL OR u.id = :userId) " +
            "AND (:status IS NULL OR o.status = :status) " +
            "AND (:startDate IS NULL OR o.orderDate >= :startDate) " +
            "AND (:endDate IS NULL OR o.orderDate <= :endDate)")
    Page<OrderSearchResponse> searchOrdersCheck(
            @Param("orderId") Long orderId,
            @Param("orderNumber") UUID orderNumber,
            @Param("userId") Long userId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            @Param("status") OrderStatus status,
            Pageable pageable
    );*/
   @Query(value = """
    SELECT new com.inventory.inventory_system.response.OrderSearchResponse(
        o.orderId, o.orderNumber, u.id, u.userName, o.orderDate, o.status)
    FROM Order o
    JOIN User u ON u.id = o.userId
    WHERE (:orderId IS NULL OR o.orderId = :orderId)
      AND (:orderNumber IS NULL OR o.orderNumber = :orderNumber)
      AND (:userId IS NULL OR u.id = :userId)
      AND (:status IS NULL OR o.status = :status)
      AND (:startDate IS NULL OR o.orderDate >= CAST(:startDate AS timestamp))
      AND (:endDate IS NULL OR o.orderDate <= CAST(:endDate AS timestamp))
""")
   Page<OrderSearchResponse> searchOrdersCheck(
           @Param("orderId") Long orderId,
           @Param("orderNumber") UUID orderNumber,
           @Param("userId") Long userId,
           @Param("startDate") LocalDateTime startDate,
           @Param("endDate") LocalDateTime endDate,
           @Param("status") OrderStatus status,
           Pageable pageable
   );







/*
    @Query("""
    SELECT new com.inventory.inventory_system.response.OrderResponse(
        ord.orderId,
        ord.orderDate,
        ord.status,
        new com.inventory.inventory_system.response.OrderItemsResponse(
            oi.price,
            p.productName,
            p.productDescription,
            p.productIngredients,
            p.productReviews,
            oi.quantity
        )
    )
    FROM Order ord
    INNER JOIN OrderItem oi ON ord.orderId = oi.orderId
    INNER JOIN Product p ON oi.productId = p.productId
    WHERE ord.user.id = :userId
""")
    List<OrderResponse> findOrdersWithItemsByUserId(Long userId);



/*
@Query("""
         SELECT new com.inventory.inventory_system.response.OrderResponse(
         o.orderId,
         o.orderDate,
         o.status,
         new com.inventory.inventory_system.response.OrderItemsResponse(
         oi.price,
         p.productName,
         p.productDescription,
         p.productIngredients,
         p.productReviews,
         oi.quantity
         )
         )
         from Order o 
         inner join OrderItem oi on oi.orderId=o.orderId
         inner join Product p on p.productId=oi.productId 
         where o.userId = :userId
""")
    List<OrderResponse> findOrdersWithItemsByUserId(Long userId);

*/
}
