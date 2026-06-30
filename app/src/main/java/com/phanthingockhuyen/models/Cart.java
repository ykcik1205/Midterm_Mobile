package com.phanthingockhuyen.models;

import java.io.Serializable;

public class Cart implements Serializable {
    private int cart_idd;
    private int user_id;
    private int product_id;
    private int quantity;

    public Cart() {
    }

    public Cart(int cart_idd, int user_ìd, int product_id, int quantity) {
        this.cart_idd = cart_idd;
        this.user_id = user_ìd;
        this.product_id = product_id;
        this.quantity = quantity;
    }

    public int getCart_idd() {
        return cart_idd;
    }

    public void setCart_idd(int cart_idd) {
        this.cart_idd = cart_idd;
    }

    public int getUser_ìd() {
        return user_id;
    }

    public void setUser_ìd(int user_ìd) {
        this.user_id = user_ìd;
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

    @Override
    public String toString() {
        return "Cart{" +
                "cart_idd=" + cart_idd +
                ", user_ìd=" + user_id +
                ", product_id=" + product_id +
                ", quantity=" + quantity +
                '}';
    }
}
