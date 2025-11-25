package com.test.store.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.test.store.exception.BusinessLogicException;
import com.test.store.exception.ResourceNotFoundException;
import com.test.store.model.Product;
import com.test.store.model.ProductType;
import com.test.store.repository.ProductRepository;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private InventoryService inventoryService;

    private Product lapiz;

    @BeforeEach
    void setUp() {
        lapiz = new Product();
        lapiz.setName("pencil");
        lapiz.setType(ProductType.STATIONERY);
        lapiz.setCurrentQuantity(18);
        lapiz.setMinimumForOrder(10);
        lapiz.setBaseSalePrice(550.0);
        lapiz.setUnitsSold(0);
    }

    // --- Prueba de Venta (sellProduct) ---

    @Test
    void sellProduct_Success_ReducesStockAndSaves() {
        when(productRepository.findById("pencil")).thenReturn(Optional.of(lapiz));
        // Devuelve el objeto modificado después de save
        when(productRepository.save(any(Product.class))).thenReturn(lapiz); 
        
        Product result = inventoryService.sellProduct("pencil", 5);

        assertEquals(13, result.getCurrentQuantity());
        assertEquals(5, result.getUnitsSold());
        verify(productRepository, times(1)).save(result); 
    }

    @Test
    void sellProduct_Failure_InsufficientStockThrowsException() {
        when(productRepository.findById("pencil")).thenReturn(Optional.of(lapiz));

        assertThrows(BusinessLogicException.class, () -> {
            inventoryService.sellProduct("pencil", 20); 
        });
        
        verify(productRepository, never()).save(any(Product.class));
    }

    @Test
    void sellProduct_Failure_ProductNotFoundThrowsException() {
        when(productRepository.findById("goma")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            inventoryService.sellProduct("goma", 1);
        });
    }

    // --- Prueba de Recepción de Stock (increaseStock) ---
    
    @Test
    void increaseStock_Success_IncreasesStockAndSaves() {
        when(productRepository.findById("pencil")).thenReturn(Optional.of(lapiz));
        // Devuelve el objeto modificado después de save
        when(productRepository.save(any(Product.class))).thenReturn(lapiz); 
        
        Product result = inventoryService.increaseStock("pencil", 50);

        assertEquals(68, result.getCurrentQuantity());
        verify(productRepository, times(1)).save(result); 
    }
}