package com.inventory.inventory_system.serviceImpl;

import com.inventory.inventory_system.entity.OrderStatus;
import com.inventory.inventory_system.repository.OrderItemRepository;
import com.inventory.inventory_system.repository.OrderRepository;
import com.inventory.inventory_system.request.OrderSearchRequest;
import com.inventory.inventory_system.request.ReportRequest;
import com.inventory.inventory_system.request.type;
import com.inventory.inventory_system.response.OrderItemsResponse;
import com.inventory.inventory_system.response.OrderSearchResponse;
import com.inventory.inventory_system.response.OrderSearchResponseDto;
import com.inventory.inventory_system.service.OrderService;
import com.inventory.inventory_system.service.ReportService;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    public String generate(ReportRequest reportRequest) {

        // 1. Map ReportRequest → OrderSearchRequest
        OrderSearchRequest orderSearchRequest = new OrderSearchRequest();
        orderSearchRequest.setOrderNumber(reportRequest.getOrderNumber());
        orderSearchRequest.setUserId(reportRequest.getUserId());

        // Start date
        if (reportRequest.getStartYear() == null || reportRequest.getStartMonth() == null || reportRequest.getDay() == null) {
            throw new IllegalArgumentException("Start Year, Start Month, and Day must not be null");
        }
        LocalDate startDate = LocalDate.of(reportRequest.getStartYear(), reportRequest.getStartMonth(), reportRequest.getDay());
        orderSearchRequest.setStartDate(startDate);

        // End date (optional)
        if (reportRequest.getEndYear() != null && reportRequest.getEndMonth() != null && reportRequest.getEndDay() != null) {
            LocalDate endDate = LocalDate.of(reportRequest.getEndYear(), reportRequest.getEndMonth(), reportRequest.getEndDay());
            if (endDate.isBefore(startDate)) throw new IllegalArgumentException("End Date cannot be before Start Date");
            orderSearchRequest.setEndDate(endDate);
        }

        // Status
        if (reportRequest.getStatus() != null) {
            orderSearchRequest.setStatus(reportRequest.getStatus().name()); // enum to String
        }

        // Pagination removed: fetch all orders
        orderSearchRequest.setPage(0);
        orderSearchRequest.setLimit(10000);
        orderSearchRequest.setSortBy("orderDate");
        orderSearchRequest.setSortDirection("ASC");

        // 2. Fetch orders
        OrderSearchResponseDto responseDto = orderService.searchOrders(orderSearchRequest);

        // 3. Populate orderItemList for each order
        List<OrderSearchResponse> orders = responseDto.getOrderSearchResponses().getContent();
        List<Long> orderIds = orders.stream().map(OrderSearchResponse::getOrderId).toList();
        List<OrderItemsResponse> allItems = orderItemRepository.findOrderItemsWithProductByOrderIds(orderIds);

        // Map orderId → items
        Map<Long, List<OrderItemsResponse>> itemsByOrderId = allItems.stream()
                .collect(Collectors.groupingBy(OrderItemsResponse::getOrderId));

        // Set items to each order
        for (OrderSearchResponse order : orders) {
            order.setOrderItemList(itemsByOrderId.getOrDefault(order.getOrderId(), Collections.emptyList()));
        }

        // 4. Generate CSV if requested
        if (reportRequest.getType() == type.CSV) {
            String filePath = System.getProperty("user.home") + File.separator + "downloads" + File.separator + "report.csv";
            return generateCsv(responseDto, filePath);
        }
        else
        {
            String filePath = System.getProperty("user.home") + File.separator + "downloads" + File.separator + "report.pdf";

            return generatePDF(responseDto, filePath);
        }


    }
    public String generateCsv(OrderSearchResponseDto responseDto, String filePath) {
        File file = new File(filePath);
        file.getParentFile().mkdirs();

        List<OrderSearchResponse> orders = responseDto.getOrderSearchResponses().getContent();
        if (orders == null || orders.isEmpty()) {
            throw new RuntimeException("No orders to write in CSV.");
        }

        try (FileWriter writer = new FileWriter(file)) {
            // Header
            writer.append("OrderId,OrderNumber,UserId,UserName,OrderDate,Status,ItemName,ItemDescription,ItemIngredients,ItemReviews,Quantity,Price\n");

            for (OrderSearchResponse order : orders) {
                for (OrderItemsResponse item : order.getOrderItemList()) {
                    writer.append(Optional.ofNullable(order.getOrderId()).map(String::valueOf).orElse("")).append(",");
                    writer.append(Optional.ofNullable(order.getOrderNumber()).map(String::valueOf).orElse("")).append(",");
                    writer.append(Optional.ofNullable(order.getUserId()).map(String::valueOf).orElse("")).append(",");
                    writer.append(Optional.ofNullable(order.getUserName()).orElse("")).append(",");
                    writer.append(Optional.ofNullable(order.getOrderDate()).map(String::valueOf).orElse("")).append(",");
                    writer.append(Optional.ofNullable(order.getStatus()).map(Enum::name).orElse("")).append(",");
                    writer.append(Optional.ofNullable(item.getProductName()).orElse("")).append(",");
                    writer.append(Optional.ofNullable(item.getProductDescription()).orElse("")).append(",");
                    writer.append(Optional.ofNullable(item.getProductIngredients()).orElse("")).append(",");
                    writer.append(Optional.ofNullable(item.getProductReviews()).orElse("")).append(",");
                    writer.append(String.valueOf(item.getQuantity())).append(",");
                    writer.append(String.valueOf(item.getPrice())).append("\n");
                }
            }

            double totalAmount = orders.stream()
                    .flatMap(o -> o.getOrderItemList().stream())
                    .mapToDouble(i -> i.getPrice() * i.getQuantity())
                    .sum();

            writer.append("\nTotal Amount,,,,,,,,,").append(String.valueOf(totalAmount)).append("\n");

        } catch (IOException e) {
            throw new RuntimeException("Error generating CSV file", e);
        }

        System.out.println("CSV generated at: " + file.getAbsolutePath());
        return filePath;
    }
    public String generatePDF(OrderSearchResponseDto responseDto, String filePath) {
        try {
            File file = new File(filePath);
            file.getParentFile().mkdirs();

            PdfWriter writer = new PdfWriter(filePath);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Title
            document.add(new Paragraph("Order Report").setBold().setFontSize(18));
            document.add(new Paragraph("\n"));

            List<OrderSearchResponse> orders = responseDto.getOrderSearchResponses().getContent();

            for (OrderSearchResponse order : orders) {
                document.add(new Paragraph("Order ID: " + order.getOrderId()));
                document.add(new Paragraph("Order Number: " + order.getOrderNumber()));
                document.add(new Paragraph("User ID: " + order.getUserId()));
                document.add(new Paragraph("User Name: " + order.getUserName()));
                document.add(new Paragraph("Order Date: " + order.getOrderDate()));
                document.add(new Paragraph("Status: " + order.getStatus()));
                document.add(new Paragraph("Items:"));

                Table table = new Table(6); // 6 columns
                table.addHeaderCell("Name");
                table.addHeaderCell("Description");
                table.addHeaderCell("Ingredients");
                table.addHeaderCell("Reviews");
                table.addHeaderCell("Quantity");
                table.addHeaderCell("Price");

                for (OrderItemsResponse item : order.getOrderItemList()) {
                    table.addCell(Optional.ofNullable(item.getProductName()).orElse(""));
                    table.addCell(Optional.ofNullable(item.getProductDescription()).orElse(""));
                    table.addCell(Optional.ofNullable(item.getProductIngredients()).orElse(""));
                    table.addCell(Optional.ofNullable(item.getProductReviews()).orElse(""));
                    table.addCell(String.valueOf(item.getQuantity()));
                    table.addCell(String.valueOf(item.getPrice()));
                }

                document.add(table);
                document.add(new Paragraph("\n"));
            }

            // Grand total
            double totalAmount = orders.stream()
                    .flatMap(o -> o.getOrderItemList().stream())
                    .mapToDouble(i -> i.getPrice() * i.getQuantity())
                    .sum();

            document.add(new Paragraph("Grand Total: " + totalAmount));

            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Error generating PDF file", e);
        }

        return filePath;
    }
}
