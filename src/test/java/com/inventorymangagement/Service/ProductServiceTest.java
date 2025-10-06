package com.inventorymangagement.Service;

import com.inventorymangagement.entity.Product;
import com.inventorymangagement.repository.ProductRepository;
import com.inventorymangagement.service.ProductService;
import com.inventorymangagement.service.ProductServicesImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ProductServiceTest {

    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    public void setup() {
        productRepository = mock(ProductRepository.class);
        productService = new ProductServicesImpl(productRepository);
    }

    @Test
    public void testIncreaseStockSuccessfully() {
        Product product = new Product();
        product.setId(1L);
        product.setStockQuantity(5);

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Product updated = productService.increaseStock(1L, 3);

        assertEquals(8, updated.getStockQuantity());
    }

    @Test
    public void testIncreaseStockNegativeQuantityThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            productService.increaseStock(1L, -1);
        });

        assertEquals("Quantity to increase must be positive", exception.getMessage());
    }

    @Test
    public void testDecreaseStockSuccessfully() {
        Product product = new Product();
        product.setId(2L);
        product.setStockQuantity(10);

        when(productRepository.findById(2L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Product updated = productService.decreaseStock(2L, 4);

        assertEquals(6, updated.getStockQuantity());
    }

    @Test
    public void testDecreaseStockNegativeQuantityThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            productService.decreaseStock(2L, -3);
        });

        assertEquals("Quantity to decrease must be positive", exception.getMessage());
    }

    @Test
    public void testDecreaseStockInsufficientStockThrowsException() {
        Product product = new Product();
        product.setId(3L);
        product.setStockQuantity(2);

        when(productRepository.findById(3L)).thenReturn(Optional.of(product));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            productService.decreaseStock(3L, 5);
        });

        assertEquals("Insufficient stock to decrease", exception.getMessage());
    }

    @Test
    public void testDecreaseStockProductNotFoundThrowsException() {
        when(productRepository.findById(100L)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            productService.decreaseStock(100L, 1);
        });

        assertEquals("Product not found", exception.getMessage());
    }

}
