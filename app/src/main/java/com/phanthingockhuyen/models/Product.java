package com.phanthingockhuyen.models;

import java.io.Serializable;

public class Product implements Serializable {
    private int product_id;
    private String product_name;
    private double original_price;
    private double promotional_price;
    private String description;
    private String image_url;
    private double rating;
    private int category_id;

    public Product() {
    }

    public Product(int product_id, String product_name, double original_price, double promotional_price, String description, String image_url, double rating, int category_id) {
        this.product_id = product_id;
        this.product_name = product_name;
        this.original_price = original_price;
        this.promotional_price = promotional_price;
        this.description = description;
        this.image_url = image_url;
        this.rating = rating;
        this.category_id = category_id;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public double getOriginal_price() {
        return original_price;
    }

    public void setOriginal_price(double original_price) {
        this.original_price = original_price;
    }

    public double getPromotional_price() {
        return promotional_price;
    }

    public void setPromotional_price(double promotional_price) {
        this.promotional_price = promotional_price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getCategory_id() {
        return category_id;
    }

    public void setCategory_id(int category_id) {
        this.category_id = category_id;
    }

    @Override
    public String toString() {
        return "Product{" +
                "product_id=" + product_id +
                ", product_name='" + product_name + '\'' +
                ", original_price=" + original_price +
                ", promotional_price=" + promotional_price +
                ", description='" + description + '\'' +
                ", image_url='" + image_url + '\'' +
                ", rating=" + rating +
                ", category_id=" + category_id +
                '}';
    }
}
