package com.example.demo.model;

public class FoodProduct extends Product {
    private String expiryDate = "2026-12-31";

    public FoodProduct(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public double getFinalPrice() {
        return price;
    }
}