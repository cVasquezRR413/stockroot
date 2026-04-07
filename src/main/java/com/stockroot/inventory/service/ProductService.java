package com.stockroot.inventory.service;

import com.stockroot.inventory.model.Product;
import com.stockroot.inventory.repository.CategoryRepository;
import com.stockroot.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // Injected from application.properties — controls the low stock alert threshold
    @Value("${app.inventory.low-stock-threshold}")
    private int lowStockThreshold;

    // Get all products
    public List<Product> getAllProducts(){

        return productRepository.findAll();

    }

    // Get single product by ID
    public Product getProductById(Long id) {

        return productRepository.findById(id)
        .orElseThrow(() -> new RuntimeException(("Product not found with id: " + id)));

    }

    // Create a new product
    public Product createProduct(Product product){

        return productRepository.save(product);

    }

    // Update an existing product
    public Product updateProduct(Long id, Product updatedProduct){

        Product existing = getProductById(id);
        existing.setName(updatedProduct.getName());
        existing.setSku(updatedProduct.getSku());
        existing.setQuantity(updatedProduct.getQuantity());
        existing.setUnit(updatedProduct.getUnit());
        existing.setPrice(updatedProduct.getPrice());
        existing.setOrganic(updatedProduct.isOrganic());
        existing.setActive(updatedProduct.isActive());
        return productRepository.save(existing);

    }

    // Delete a product
    public void deleteProduct(Long id){

        productRepository.deleteById(id);

    }

    /**
     * Threshold is configurable via app.inventory.low-stock-threshold
     * in application.properties — defaults to 10 units.
     * */
    public List<Product> getLowStockProducts(){

        return productRepository.findAll().stream()
                .filter(p -> p.getQuantity() <= lowStockThreshold)
                .toList();

    }




}
