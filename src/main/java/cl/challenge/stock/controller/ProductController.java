package cl.challenge.stock.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import cl.challenge.stock.annotation.ApiV1Controller;
import cl.challenge.stock.dto.ApiResponse;
import cl.challenge.stock.dto.StockDto.DecreaseRequest;
import cl.challenge.stock.dto.StockDto.ProductResponse;
import cl.challenge.stock.service.ProductoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@ApiV1Controller
@AllArgsConstructor
public class ProductController {

    private final ProductoService productService;

    @GetMapping("/products/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProduct(@PathVariable Long id) {
        ProductResponse product = productService.getProduct(id);
        return ResponseEntity.ok(ApiResponse.success("Product retrieved successfully", product));
    }

    @PostMapping("/products/{id}/decrease")
    public ResponseEntity<ApiResponse<ProductResponse>> decreaseStock(
            @PathVariable Long id,
            @Valid @RequestBody DecreaseRequest request) {

        ProductResponse product = productService.decreaseStock(id, request.quantity());
        return ResponseEntity.ok(ApiResponse.success("Stock decreased successfully", product));
    }

}
