package com.example.demo.controller;

import com.example.demo.model.*;
import com.example.demo.service.ProductManager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductController {

    private final ProductManager manager;

    public ProductController(ProductManager manager) {
        this.manager = manager;
    }

    @GetMapping("/")
    public String index(Model model, @RequestParam(required = false) String keyword) {
        List<Product> products;
        if (keyword != null && !keyword.isEmpty()) {
            products = manager.searchByName(keyword);
        } else {
            products = manager.getAll();
        }

        model.addAttribute("products", products);
        model.addAttribute("totalValue", manager.getTotalValue());
        return "index";
    }

    @PostMapping("/add")
    public String addProduct(@RequestParam String id,
            @RequestParam String name,
            @RequestParam double price,
            @RequestParam String type) {
        if ("ELECTRO".equals(type)) {
            manager.addProduct(new ElectronicProduct(id, name, price));
        } else {
            manager.addProduct(new FoodProduct(id, name, price));
        }
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable String id) {
        manager.deleteById(id);
        return "redirect:/";
    }
}