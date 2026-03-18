package cl.challenge.stock.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.challenge.stock.dto.StockDto;
import cl.challenge.stock.entities.Product;
import cl.challenge.stock.exception.InsufficientStockException;
import cl.challenge.stock.exception.ProductNotFoundException;
import cl.challenge.stock.repository.ProductRepository;
import cl.challenge.stock.service.impl.ProductoServiceImpl;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductoServiceImpl productoService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product("Test Product", "TEST-001", 50, 1000);
        try {
            var idField = Product.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(product, 1L);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    @DisplayName("getProduct: Return product details when product exist")
    void getProduct_success() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        StockDto.ProductResponse response = productoService.getProduct(1L);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("Test Product");
        assertThat(response.sku()).isEqualTo("TEST-001");
        assertThat(response.stock()).isEqualTo(50);
    }

    @Test
    @DisplayName("getProduct: Throws ProductNotFoundException when product does not exist")
    void getProduct_notFound() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productoService.getProduct(99L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("decreaseStock: reduces stock correctly")
    void decreaseStock_success() {
        when(productRepository.findByIdWithLock(1L)).thenReturn(Optional.of(product)); // ← cambiado
        when(productRepository.save(any(Product.class))).thenReturn(product);

        StockDto.ProductResponse response = productoService.decreaseStock(1L, 10);

        assertThat(response.stock()).isEqualTo(40);
        verify(productRepository).save(product);
    }

    @Test
    @DisplayName("decreaseStock: reduces stock to zero correctly")
    void decreaseStock_reacheszero() {
        when(productRepository.findByIdWithLock(1L)).thenReturn(Optional.of(product)); // ← cambiado
        when(productRepository.save(any(Product.class))).thenReturn(product);

        StockDto.ProductResponse response = productoService.decreaseStock(1L, 50);

        assertThat(response.stock()).isEqualTo(0);
    }

    @Test
    @DisplayName("decreaseStock: throws InsufficientStockException when quantity exceeds stock")
    void decreaseStock_insufficientStock() {
        when(productRepository.findByIdWithLock(1L)).thenReturn(Optional.of(product)); // ← cambiado

        assertThatThrownBy(() -> productoService.decreaseStock(1L, 100))
                .isInstanceOf(InsufficientStockException.class)
                .hasMessageContaining("50")
                .hasMessageContaining("100");

        verify(productRepository, never()).save(any());
    }

    @Test
    @DisplayName("decreaseStock: throws ProductNotFoundException when product does not exist")
    void decreaseStock_productNotFound() {
        when(productRepository.findByIdWithLock(99L)).thenReturn(Optional.empty()); // ← cambiado

        assertThatThrownBy(() -> productoService.decreaseStock(99L, 5))
                .isInstanceOf(ProductNotFoundException.class);

        verify(productRepository, never()).save(any());
    }

    @Test
    @DisplayName("decreaseStock: save only once per call")
    void decreaseStock_savesOnce() {
        when(productRepository.findByIdWithLock(1L)).thenReturn(Optional.of(product)); // ← cambiado
        when(productRepository.save(any())).thenReturn(product);

        productoService.decreaseStock(1L, 1);

        verify(productRepository, times(1)).save(product);
    }
}