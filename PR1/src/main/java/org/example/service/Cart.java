package org.example.service;

import org.example.models.Product;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<Product> products;
    public Cart(){
        products = new ArrayList<>();
    }
    public void addProduct(Product product){
        products.add(product);
    }
    public void removeProduct(Product product){
        products.remove(product);
    }
    public List<Product> getProducts(){
        return new ArrayList<>(products);
    }
    public double getTotalPrice(){
        double totalPrice = 0;
        for(Product product : products){
            totalPrice += product.getPrice();
        }
        return totalPrice;
    }
    public void clearCart(){
        products.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        System.out.println();

        for (Product product : products) {
            sb.append(product.toString()).append("\n");
        }

        sb.append("Загальна вартість: ").append(getTotalPrice());
        return sb.toString();
    }
}
