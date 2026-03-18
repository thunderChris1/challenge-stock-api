package cl.challenge.stock.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.challenge.stock.dto.StockDto;
import cl.challenge.stock.dto.StockDto.ProductResponse;
import cl.challenge.stock.entities.Product;
import cl.challenge.stock.exception.InsufficientStockException;
import cl.challenge.stock.exception.ProductNotFoundException;
import cl.challenge.stock.repository.ProductRepository;
import cl.challenge.stock.service.ProductoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductoServiceImpl implements ProductoService {

    private final ProductRepository productRepository;

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return buildResponse(product);
    }

    @Override
    @Transactional
    public ProductResponse decreaseStock(Long id, Integer quantity) {
        log.info("[decreaseStock] Update stock for produc id={}, quantity={}", id, quantity);
        Product product = productRepository.findByIdWithLock(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        if (product.getStock() < quantity) {
            log.warn("[decreaseStock] Insufficient stock for product id={}, available={}", id, quantity);
            throw new InsufficientStockException(product.getStock(), quantity);
        }

        product.setStock(product.getStock() - quantity);
        productRepository.save(product);

        log.info("[decreaseStock] Stock updated successfully for product id={}, stock}={}", id, product.getStock());

        return buildResponse(product);

    }

    private StockDto.ProductResponse buildResponse(Product product) {
        return new StockDto.ProductResponse(product.getId(),
                product.getName(),
                product.getSku(),
                product.getStock(),
                product.getPrice());
    }

}
