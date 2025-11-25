package com.test.store.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.test.store.exception.BusinessLogicException;
import com.test.store.model.OrderRequest;
import com.test.store.model.OrderStatus;
import com.test.store.model.Product;
import com.test.store.repository.OrderRequestRepository;


@ExtendWith(MockitoExtension.class)
class OrderManagementServiceTest {
    
    @Mock 
    private OrderRequestRepository orderRequestRepository;
    @Mock 
    private InventoryService inventoryService; 

    @InjectMocks
    private OrderManagementService orderManagementService;
    
    // --- Prueba de Recepción de Pedido (receiveOrder) ---

    @Test
    void receiveOrder_Success_UpdatesStatusAndCallsInventory() {
        // 1. Configurar Mocks:
        OrderRequest pendingRequest = new OrderRequest("pencil", 50, OrderStatus.PENDING);
        pendingRequest.setIdRequest(1L);

        when(orderRequestRepository.findById(1L)).thenReturn(Optional.of(pendingRequest));
        
        // 2. Simular la respuesta de InventoryService (SRP: El inventario se encarga de aumentar el stock)
        Product updatedProduct = mock(Product.class);
        when(inventoryService.increaseStock("pencil", 50)).thenReturn(updatedProduct);

        // 3. Ejecutar
        orderManagementService.receiveOrder(1L);

        // 4. Verificar:
        // A. Verificamos que se llamó al servicio de stock 
        verify(inventoryService, times(1)).increaseStock("pencil", 50);
        
        // B. Verificamos que el estado del pedido se actualizó
        assertEquals(OrderStatus.RECEIVED, pendingRequest.getStatus());
        verify(orderRequestRepository, times(1)).save(pendingRequest); 
    }

    @Test
    void receiveOrder_Failure_AlreadyReceivedThrowsException() {
        // 1. Configurar Mocks: Pedido ya en estado RECEIVED
        OrderRequest receivedRequest = new OrderRequest("pencil", 50, OrderStatus.RECEIVED);
        receivedRequest.setIdRequest(2L);
        when(orderRequestRepository.findById(2L)).thenReturn(Optional.of(receivedRequest));

        // 2. Ejecutar y Verificar
        assertThrows(BusinessLogicException.class, () -> {
            orderManagementService.receiveOrder(2L);
        });
        
        // 3. Verificar que NUNCA se intentó actualizar el inventario
        verify(inventoryService, never()).increaseStock(anyString(), anyInt());
    }
}