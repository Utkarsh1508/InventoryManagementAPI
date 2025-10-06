package com.inventorymangagement.service;

import com.inventorymangagement.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface ProductService {
    Product createProduct(Product product);
    Optional<Product> getProductById(Long id);
    List<Product> getallProduct();
    Product updateProduct(Long id, Product updatedProduct);
    void deleteProduct(Long id);
    Product increaseStock(Long id, int quantity);
    Product decreaseStock(Long id, int quantity) throws IllegalArgumentException;
    List<Product> getLowStockProducts();

}
