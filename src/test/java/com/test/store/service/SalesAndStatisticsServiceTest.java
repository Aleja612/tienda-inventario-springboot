package com.test.store.service;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.test.store.dto.StatisticsDto;
import com.test.store.model.Product;
import com.test.store.model.Sale;
import com.test.store.repository.ProductRepository;
import com.test.store.repository.SaleRepository;

@ExtendWith(MockitoExtension.class)
class SalesAndStatisticsServiceTest {

    @Mock
    private SaleRepository saleRepository;
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private SalesAndStatisticsService salesService;

    // --- Prueba de Registro de Venta (registerSale) ---

    @Test
    void registerSale_Success_CalculatesTotalAndSaves() {
        // Mockito devuelve el mismo objeto Sale que se le pasó al método save
        when(saleRepository.save(any(Sale.class))).thenAnswer(invocation -> {
            Sale saleToSave = invocation.getArgument(0);
            return saleToSave;
        });

        // Simulamos la venta de 10 unidades a precio final de 100.0
        Sale result = salesService.registerSale("bread", 10, 100.0);

        assertEquals(1000.0, result.getTotalSale());
        verify(saleRepository, times(1)).save(any(Sale.class));
    }

    // --- Prueba de Estadísticas (getStatistics) ---

    @Test
    void getStatistics_Success_CalculatesAverageCorrectly() {
        // Configurar Mocks para el cálculo:
        when(saleRepository.sumTotalSale()).thenReturn(1500.0); 
        when(productRepository.sumUnitsSold()).thenReturn(10L); 
        
        Product mostSold = mock(Product.class);
        when(mostSold.getName()).thenReturn("coke");
        when(productRepository.findTopByOrderByUnitsSoldDesc()).thenReturn(Optional.of(mostSold));
        
        // Ejecutar
        StatisticsDto stats = salesService.getStatistics();

        // Verificar: Promedio = 1500.0 / 10 = 150.0
        assertEquals(150.0, stats.getAverageSaleValue());
        assertEquals("coke", stats.getMostSoldProduct());
    }

    @Test
    void getStatistics_ZeroSales_ReturnsZeroAndN_A() {
        // Configurar Mocks: No hay ingresos ni unidades vendidas
        when(saleRepository.sumTotalSale()).thenReturn(null); 
        when(productRepository.sumUnitsSold()).thenReturn(0L); 
        when(productRepository.findTopByOrderByUnitsSoldDesc()).thenReturn(Optional.empty()); 
        
        StatisticsDto stats = salesService.getStatistics();

        assertEquals(0.0, stats.getTotalRevenue());
        assertEquals(0.0, stats.getAverageSaleValue());
        assertEquals("N/A", stats.getMostSoldProduct());
    }
}
