package com.example.demo.model;

public class ElectronicProduct extends Product {
    private int warrantyMonths = 12;
    private String brand = "Sony";

    public ElectronicProduct(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public double getFinalPrice() {
        return price + (price * 0.1);
    }
}