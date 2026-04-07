package com.stockroot.inventory.service;

import com.stockroot.inventory.model.Product;
import com.stockroot.inventory.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product testProduct;

    @BeforeEach
    void setUp(){
        testProduct = new Product();
        testProduct.setId(1L);
        testProduct.setName("Honeycrisp Apples");
        testProduct.setSku("PRD-001");
        testProduct.setQuantity(120);
        testProduct.setUnit("lb");
        testProduct.setPrice(new BigDecimal("2.99"));
        testProduct.setOrganic(true);
        testProduct.setActive(true);

        // Needs to be manually set due to lowStockThreshold normally being set by @Value
        ReflectionTestUtils.setField(productService, "lowStockThreshold", 10);
    }

    @Test
    void getAllProducts_returnsList() {
        when(productRepository.findAll()).thenReturn(List.of(testProduct));

        List<Product> result = productService.getAllProducts();

        assertEquals(1, result.size());
        assertEquals("Honeycrisp Apples", result.get(0).getName());
    }

    @Test
    void getProductById_returnsProduct() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        Product result = productService.getProductById(1L);

        assertNotNull(result);
        assertEquals("PRD-001", result.getSku());
    }

    @Test
    void getProductById_throwsWhenNotFound() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> productService.getProductById(99L));
    }

    @Test
    void createProduct_savesAndReturns() {
        when(productRepository.save(testProduct)).thenReturn(testProduct);

        Product result = productService.createProduct(testProduct);

        assertNotNull(result);
        verify(productRepository, times(1)).save(testProduct);
    }

    @Test
    void getLowStockProducts_returnsLowStock() {
        testProduct.setQuantity(5);
        when(productRepository.findAll()).thenReturn(List.of(testProduct));

        List<Product> result = productService.getLowStockProducts();

        assertEquals(1, result.size());
    }

}
