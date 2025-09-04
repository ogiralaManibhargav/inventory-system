package com.inventory.inventory_system.serviceImpl;

import com.inventory.inventory_system.entity.Order;
import com.inventory.inventory_system.entity.OrderItem;
import com.inventory.inventory_system.entity.OrderStatus;
import com.inventory.inventory_system.entity.Product;
import com.inventory.inventory_system.events.CustomSpringEvent;
import com.inventory.inventory_system.repository.OrderItemRepository;
import com.inventory.inventory_system.repository.OrderRepository;
import com.inventory.inventory_system.repository.ProductRepository;
import com.inventory.inventory_system.repository.UserRepository;
import com.inventory.inventory_system.request.OrderProductRequest;
import com.inventory.inventory_system.request.OrderRequest;
import com.inventory.inventory_system.request.OrderSearchRequest;
import com.inventory.inventory_system.response.OrderItemsResponse;
import com.inventory.inventory_system.response.OrderResponse;
import com.inventory.inventory_system.response.OrderSearchResponse;
import com.inventory.inventory_system.response.OrderSearchResponseDto;
import com.inventory.inventory_system.service.OrderService;
import jakarta.persistence.criteria.Predicate;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

import static com.inventory.inventory_system.utils.SecurityUtils.getCurrentUsername;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
   

    @Override
    @Transactional
    public String placeOrder(OrderRequest orderRequest) {
        List<OrderItem> orderList = new ArrayList<>();
        List<OrderProductRequest> products = orderRequest.getProducts();
        for (OrderProductRequest orderProductRequest : products) {
            Product byProductId = productRepository.findByProductId(orderProductRequest.getProductId());
            if (byProductId == null) {
                throw new RuntimeException("Product is not found with this id " + orderProductRequest.getProductId());
            }
            if (orderProductRequest.getQuantity() > byProductId.getStockQuantity()) {
                throw new RuntimeException("You cannot place this order because this product " + orderProductRequest.getProductId() + " has the stock " + byProductId.getStockQuantity());

            }
            OrderItem orderItem = new OrderItem();
            orderItem.setQuantity(orderProductRequest.getQuantity());
            orderItem.setProductId(orderProductRequest.getProductId());
            orderItem.setPrice(byProductId.getPrice());


            orderList.add(orderItem);
        }

        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setOrderNumber(UUID.randomUUID());
        String currentUsername = getCurrentUsername();

        order.setUserId(userRepository.findByUserName(currentUsername).get().getId());
        order.setStatus(OrderStatus.COMPLETED);

        Order save = orderRepository.save(order);
        orderList.forEach(orderItem -> orderItem.setOrderId(save.getOrderId()));

//here u need to publish the event with orderList
        List<OrderItem> orderItems = orderItemRepository.saveAll(orderList);

        applicationEventPublisher.publishEvent(new CustomSpringEvent(this,orderItems));
        return "Order placed Sucessfully";
    }

    @Override
    public List<OrderResponse> viewOrders(Long userId) {
        /*
    List<OrderResponse> orderResponseList  = new ArrayList<>();

        List<Order> byId = orderRepository.findByUserId(userId);// order detatils



        for(Order order : byId) {
            OrderResponse orderResponse = new OrderResponse();
            orderResponse.setOrderDate(order.getOrderDate());
            orderResponse.setStatus(order.getStatus());
            orderResponse.setOrderId(order.getOrderId());
            orderResponse.setOrderItemsResponseList(orderRepository.findAllProducts(order.getOrderId()));
            orderResponseList.add(orderResponse);

        }
        return orderResponseList;

       // return orderRepository.findOrdersWithItemsByUserId(userId);*/

            List<Object[]> rows = orderRepository.findOrdersAndProducts(userId);
            Map<Long, OrderResponse> orderMap = new LinkedHashMap<>();

            for (Object[] row : rows) {
                Long orderId = (Long) row[0];
                OrderResponse orderResponse = orderMap.computeIfAbsent(orderId, id -> {
                    OrderResponse resp = new OrderResponse();
                    resp.setOrderId(orderId);
                    resp.setOrderDate((LocalDateTime) row[1]);
                    resp.setStatus((OrderStatus) row[2]);

                    resp.setOrderItemsResponseList(new ArrayList<>());
                    return resp;
                });

                OrderItemsResponse item = new OrderItemsResponse(
                        (double) row[3],
                        (String) row[4],
                        (String) row[5],
                        (String) row[6],
                        (String) row[7],
                        (Integer) row[8]
                );
                orderResponse.getOrderItemsResponseList().add(item);
            }

            return new ArrayList<>(orderMap.values());


    }

    @Override
    public String updtateStatus(Long orderId,String status) {

        Optional<Order> byId = orderRepository.findById(orderId);
        if(byId.isEmpty())
        {
            throw new RuntimeException("orderId is not present");
        }
        Order order = byId.get();

        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
        orderRepository.save(order);
        return "Order updated Sucessfully";
    }

    @Override
    @Transactional
    public String cancelOrder(Long orderId) {

        Optional<Order> byId = orderRepository.findByorderIdAndStatus(orderId,OrderStatus.COMPLETED);
        if(byId.isEmpty())
        {
            throw new RuntimeException("orderId is not present");
        }
        Order order = byId.get();
        if (ChronoUnit.HOURS.between(order.getOrderDate(), LocalDateTime.now()) > 24) {
            return "Order cannot be cancelled after 24 hours.";
        }

        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);

        List<OrderItem> byOrderId = orderItemRepository.findByOrderId(orderId);

        if(byOrderId.isEmpty())
        {
            throw new RuntimeException("orderItemId is not present");

        }
           List<Product> productList = new ArrayList<>();
        for(OrderItem orderItem: byOrderId)
        {
            Product product = productRepository.findByProductId(orderItem.getProductId());
            product.setStockQuantity(orderItem.getQuantity()+product.getStockQuantity());
            productList.add(product);
        }
        productRepository.saveAll(productList);


        return "order is cancelled Sucessfully";
    }

    @Override
    public OrderSearchResponseDto searchOrders(OrderSearchRequest orderSearchRequest) {
        if (orderSearchRequest.getStatus() != null && orderSearchRequest.getStatus().name().isEmpty()) {
            orderSearchRequest.setStatus(null);
        }
        if (orderSearchRequest.getStartDate() != null && orderSearchRequest.getEndDate() != null && orderSearchRequest.getStartDate().isAfter(orderSearchRequest.getEndDate())) {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }
        ////////////////
        int page = Math.max(orderSearchRequest.getPage() - 1, 0); // ensures non-negative
        int limit = orderSearchRequest.getLimit() > 0 ? orderSearchRequest.getLimit() : 10000;

        //////////
        Page<OrderSearchResponse> responsePage = null;
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        OrderSearchResponseDto orderSearchResponseDto = new OrderSearchResponseDto();
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(role -> role.getAuthority().equals("ROLE_ADMIN"));
        boolean isSystem = auth.getAuthorities().stream()
                .anyMatch(role -> role.getAuthority().equals("ROLE_SYSTEM"));

        String username = null;
        if (isAdmin || isSystem) {
            // Case 1: Admin → can search for any userId, but optional
            if (orderSearchRequest.getUserId() != null) {
                // lookup username by requested userId
                username = userRepository.findById(orderSearchRequest.getUserId())
                        .orElseThrow(() -> new RuntimeException("User not found"))
                        .getUserName();

            }
        } else {
            // Case 2: Normal customer → only own orders
            username = auth.getName();
            Long userId = userRepository.findByUserName(username)
                    .orElseThrow(() -> new RuntimeException("User not found"))
                    .getId();

            // force overwrite request userId
            orderSearchRequest.setUserId(userId);


        }
        Page<OrderSearchResponse> orderSearchResponses = null;

      /* Pageable paging = PageRequest.of(
                orderSearchRequest.getPage() - 1,
                orderSearchRequest.getLimit(),
                Sort.by(Sort.Direction.fromString(orderSearchRequest.getSortDirection()), orderSearchRequest.getSortBy())
        );*/
       Pageable paging = PageRequest.of(
        page,
        limit,
        Sort.by(Sort.Direction.fromString(orderSearchRequest.getSortDirection()),
                orderSearchRequest.getSortBy())
);


        if (orderSearchRequest.getOrderId() == null
                && orderSearchRequest.getOrderNumber() == null
                && orderSearchRequest.getStartDate() == null
                && orderSearchRequest.getEndDate() == null
                && orderSearchRequest.getUserId() == null
                && orderSearchRequest.getStatus() == null) {

            orderSearchResponses = orderRepository.findAllOrders(paging);

        } else {
            // Inside your service method
            LocalDate startDate = orderSearchRequest.getStartDate();
            LocalDate endDate = orderSearchRequest.getEndDate();

// Convert LocalDate -> LocalDateTime safely
            LocalDateTime startDateTime = (startDate != null) ? startDate.atStartOfDay() : null;
            LocalDateTime endDateTime = (endDate != null) ? endDate.atTime(LocalTime.MAX) : null;

// Use Specification for dynamic filtering
            Page<Order> orderSearchResponses1 = orderRepository.findAll((root, query, cb) -> {
                List<Predicate> predicates = new ArrayList<>();

                if (orderSearchRequest.getOrderId() != null) {
                    predicates.add(cb.equal(root.get("orderId"), orderSearchRequest.getOrderId()));
                }
                if (orderSearchRequest.getOrderNumber() != null) {
                    predicates.add(cb.equal(root.get("orderNumber"), orderSearchRequest.getOrderNumber()));
                }
                if (orderSearchRequest.getUserId() != null) {
                    predicates.add(cb.equal(root.get("userId"), orderSearchRequest.getUserId()));

                }
                if (orderSearchRequest.getStatus() != null) {
                    predicates.add(cb.equal(root.get("status"), orderSearchRequest.getStatus()));
                }
                if (startDateTime != null) {
                    predicates.add(cb.greaterThanOrEqualTo(root.get("orderDate"), startDateTime));
                }
                if (endDateTime != null) {
                    predicates.add(cb.lessThanOrEqualTo(root.get("orderDate"), endDateTime));
                }

                return cb.and(predicates.toArray(new Predicate[0]));
            }, paging);
//

            //

// Optional: if you need a DTO instead of entity

            String finalUsername = username;
            responsePage = orderSearchResponses1.map(order -> {
                OrderSearchResponse dto = new OrderSearchResponse();
                dto.setOrderId(order.getOrderId());
                dto.setOrderNumber(order.getOrderNumber());
                dto.setUserId(order.getUserId());
                dto.setUserName(finalUsername);
                dto.setOrderDate(order.getOrderDate().toLocalDate());
                dto.setStatus(order.getStatus());

                //  dto.setOrderItemList(orderItemRepository.findOrderItemsWithProductByOrderIds((dto.getOrderId()));
                return dto;
            });

            List<Long> orderIds = responsePage.getContent().stream()
                    .map(OrderSearchResponse::getOrderId)
                    .toList();

            List<OrderItemsResponse> allItems = orderItemRepository.findOrderItemsWithProductByOrderIds(orderIds);

// Group items by orderId
            Map<Long, List<OrderItemsResponse>> itemsByOrderId = allItems.stream()
                    .collect(Collectors.groupingBy(OrderItemsResponse::getOrderId));

// Set items in each order
            responsePage = responsePage.map(order -> {
                order.setOrderItemList(itemsByOrderId.getOrDefault(order.getOrderId(), Collections.emptyList()));
                return order;
            });

            orderSearchResponseDto.setOrderSearchResponses(responsePage);

        }


        List<Long> orderIds = responsePage.getContent().stream()
                .map(OrderSearchResponse::getOrderId)
                .toList();

        Double totalAmount = orderItemRepository.findTotalAmountByOrderIds(orderIds);

        System.out.println("Total amount for current page: " + totalAmount);



        orderSearchResponseDto.setTotalAmount(totalAmount);

        return orderSearchResponseDto;
    }


}
