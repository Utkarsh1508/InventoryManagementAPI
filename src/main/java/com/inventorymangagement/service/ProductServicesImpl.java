package com.inventorymangagement.service;

import com.inventorymangagement.entity.Product;
import com.inventorymangagement.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServicesImpl implements ProductService{
    private final ProductRepository productRepository;
    public ProductServicesImpl(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    @Override
    public Product createProduct(Product product) {
        if(product.getStockQuantity()  == null || product.getStockQuantity() < 0){
            product.setStockQuantity(0);
        }
        return productRepository.save(product);
    }

    @Override
    public Optional<Product> getProductById(Long id) {

        return productRepository.findById(id);
    }

    @Override
    public List<Product> getallProduct() {
        return productRepository.findAll();
    }

    @Override
    public Product updateProduct(Long id, Product updatedProduct) {
        return productRepository.findById(id).map(existingProduct -> {
            existingProduct.setName(updatedProduct.getName());
            existingProduct.setDescription(updatedProduct.getDescription());

            int newStock = updatedProduct.getStockQuantity() != null ? updatedProduct.getStockQuantity() : existingProduct.getStockQuantity();
            existingProduct.setStockQuantity(Math.max(newStock, 0));
            existingProduct.setLowStockThreshold(updatedProduct.getLowStockThreshold());
            return  productRepository.save(existingProduct);
        }).orElseThrow(()-> new IllegalArgumentException("Product not found"));
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public Product increaseStock(Long id, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity to increase must be positive");
        }

        return productRepository.findById(id).map(product -> {
            product.setStockQuantity(product.getStockQuantity() + quantity);
            return productRepository.save(product);
        }).orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }

    @Override
    public Product decreaseStock(Long id, int quantity) throws IllegalArgumentException {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity to decrease must be positive");
        }
        return productRepository.findById(id).map(product -> {
            int currentStock = product.getStockQuantity();
            if (currentStock < quantity) {
                throw new IllegalArgumentException("Insufficient stock to decrease");
            }
            product.setStockQuantity(currentStock - quantity);
            return productRepository.save(product);
        }).orElseThrow(() -> new IllegalArgumentException("Product not found"));

    }

    @Override
    public List<Product> getLowStockProducts() {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getLowStockThreshold() != null && p.getStockQuantity() <= p.getLowStockThreshold())
                .toList();
    }
}
