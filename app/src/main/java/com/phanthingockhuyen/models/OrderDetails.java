package com.phanthingockhuyen.models;

import java.io.Serializable;

public class OrderDetails implements Serializable {
    private int order_detail_id;
    private int order_id;
    private int product_id;
    private int quantity;
    private double price_at_purchase;

    public OrderDetails() {
    }

    public OrderDetails(int order_detail_id, int order_id, int product_id, int quantity, double price_at_purchase) {
        this.order_detail_id = order_detail_id;
        this.order_id = order_id;
        this.product_id = product_id;
        this.quantity = quantity;
        this.price_at_purchase = price_at_purchase;
    }

    public int getOrder_detail_id() {
        return order_detail_id;
    }

    public void setOrder_detail_id(int order_detail_id) {
        this.order_detail_id = order_detail_id;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice_at_purchase() {
        return price_at_purchase;
    }

    public void setPrice_at_purchase(double price_at_purchase) {
        this.price_at_purchase = price_at_purchase;
    }

    @Override
    public String toString() {
        return "OrderDetails{" +
                "order_detail_id=" + order_detail_id +
                ", order_id=" + order_id +
                ", product_id=" + product_id +
                ", quantity=" + quantity +
                ", price_at_purchase=" + price_at_purchase +
                '}';
    }
}
