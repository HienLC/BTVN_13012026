package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductManager {
    private List<Product> listProduct = new ArrayList<>();

    public void addProduct(Product p) {
        listProduct.add(p);
    }

    public List<Product> getAll() {
        return listProduct;
    }

    public void deleteById(String id) {
        listProduct.removeIf(p -> p.getId().equalsIgnoreCase(id));
    }

    public List<Product> searchByName(String name) {
        return listProduct.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public double getTotalValue() {
        return listProduct.stream().mapToDouble(Product::getFinalPrice).sum();
    }
}