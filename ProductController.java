package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    static class Product {

        private String productId;
        private String name;
        private double price;

        public Product() {
        }

        public Product(String productId, String name, double price) {
            this.productId = productId;
            this.name = name;
            this.price = price;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }

    private final List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product("P001", "Laptop", 1500));
        products.add(new Product("P002", "Mouse", 25));
    }

    @PutMapping("/{productId}")
    public Object updateProduct(
            @PathVariable String productId,
            @RequestBody Product product) {

        for (Product p : products) {
            if (p.getProductId().equals(productId)) {

                p.setName(product.getName());
                p.setPrice(product.getPrice());

                return p;
            }
        }

        return "Product not found";
    }

    @DeleteMapping("/{productId}")
    public String deleteProduct(
            @PathVariable String productId) {

        for (Product p : products) {
            if (p.getProductId().equals(productId)) {

                products.remove(p);

                return "Delete product successfully";
            }
        }

        return "Product not found";
    }
}