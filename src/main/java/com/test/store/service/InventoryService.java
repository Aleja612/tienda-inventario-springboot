package com.test.store.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.test.store.exception.BusinessLogicException;
import com.test.store.exception.ResourceNotFoundException;
import com.test.store.model.Product;
import com.test.store.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class InventoryService {
    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }

    @Transactional
    public Product sellProduct(String productName, int quantity) {
        Product product = productRepository.findById(productName)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + productName));

        if (!product.sell(quantity)) {
            throw new BusinessLogicException("Insufficient stock for sale: " + productName);
        }
        return productRepository.save(product);
    }

    @Transactional
    public Product increaseStock(String productName, int quantityReceived) {
        Product product = productRepository.findById(productName)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + productName));

        product.setCurrentQuantity(product.getCurrentQuantity() + quantityReceived);
        return productRepository.save(product);
    }
}
