package com.inventory.inventory_system.response;

public class OrderItemsResponse {

   private int quantity;

    private double price;
    private String productName;

    private String productDescription;

    private String productIngredients;

    private String productReviews;

     private Long orderId;
    public OrderItemsResponse( double price, String productName, String productDescription, String productIngredients, String productReviews,int quantity) {

        this.price = price;
        this.productName = productName;
        this.productDescription = productDescription;
        this.productIngredients = productIngredients;
        this.productReviews = productReviews;
        this.quantity=  quantity;
    }

    public OrderItemsResponse(
            Long orderId,          // first
            double price,          // second
            String productName,
            String productDescription,
            String productIngredients,
            String productReviews,
            int quantity           // last
    ) {
        this.orderId = orderId;
        this.price = price;
        this.productName = productName;
        this.productDescription = productDescription;
        this.productIngredients = productIngredients;
        this.productReviews = productReviews;
        this.quantity = quantity;
    }
    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductIngredients() {
        return productIngredients;
    }

    public void setProductIngredients(String productIngredients) {
        this.productIngredients = productIngredients;
    }

    public String getProductReviews() {
        return productReviews;
    }

    public void setProductReviews(String productReviews) {
        this.productReviews = productReviews;
    }
}
