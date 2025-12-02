package org.example.service;

import lombok.AllArgsConstructor;
import org.example.models.Product;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
public class SearchItem {
    private List<Product> products;
    public List<Product> searchByName(String name) {
        List<Product> result = new ArrayList<>();
        String searchItem = name.toLowerCase().trim();

        for (Product product : products) {
            if (product.getName().toLowerCase().contains(searchItem)) {
                result.add(product);
            }
        }
        return result;
    }

    public List<Product> searchByCategory(String categoryName) {
        List<Product> result = new ArrayList<>();
        String searchItem = categoryName.toLowerCase().trim();

        for (Product product : products) {
            if (product.getCategory().getName().toLowerCase().contains(searchItem)) {
                result.add(product);
            }
        }
        return result;
    }

    public List<Product> search(String searchTerm) {
        List<Product> result = new ArrayList<>();
        String term = searchTerm.toLowerCase().trim();

        for (Product product : products) {
            if (product.getName().toLowerCase().contains(term)||product.getCategory().getName().toLowerCase().contains(term)) {
                result.add(product);
            }
        }
        return result;
    }
}
