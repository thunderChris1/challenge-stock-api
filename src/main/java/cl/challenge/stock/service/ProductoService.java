package cl.challenge.stock.service;

import cl.challenge.stock.dto.StockDto;

public interface ProductoService {

    StockDto.ProductResponse getProduct(Long id);

    StockDto.ProductResponse decreaseStock(Long id, Integer quantity);
}
