package cl.challenge.stock.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class StockDto {

        public record DecreaseRequest(
                        @NotNull(message = "quantity is required") @Min(value = 1, message = "quantity must be at least 1") Integer quantity) {
        }

        public record ProductResponse(
                        Long id,
                        String name,
                        String sku,
                        Integer stock,
                        Integer price) {
        }

}
