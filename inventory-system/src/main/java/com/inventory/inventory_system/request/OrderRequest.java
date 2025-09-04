package com.inventory.inventory_system.request;

import java.util.List;

public class OrderRequest {
    private List<OrderProductRequest> products;

    public List<OrderProductRequest> getProducts() {
        return products;
    }

    public void setProducts(List<OrderProductRequest> products) {
        this.products = products;
    }
}
