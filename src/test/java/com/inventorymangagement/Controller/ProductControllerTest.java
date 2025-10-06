package com.inventorymangagement.Controller;

import com.inventorymangagement.controller.ProductController;
import com.inventorymangagement.service.ProductService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Test
    public void decreaseStock_insufficientStock_returnsBadRequest() throws Exception {
        // Mock service to throw IllegalArgumentException for insufficient stock
        when(productService.decreaseStock(anyLong(), Mockito.anyInt()))
                .thenThrow(new IllegalArgumentException("Insufficient stock to decrease"));

        mockMvc.perform(post("/api/products/1/decrease-stock")
                        .param("quantity", "5"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Insufficient stock to decrease"));
    }

    @Test
    public void decreaseStock_negativeQuantity_returnsBadRequest() throws Exception {
        when(productService.decreaseStock(anyLong(), Mockito.anyInt()))
                .thenThrow(new IllegalArgumentException("Quantity to decrease must be positive"));

        mockMvc.perform(post("/api/products/1/decrease-stock")
                        .param("quantity", "-3"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Quantity to decrease must be positive"));
    }
}
