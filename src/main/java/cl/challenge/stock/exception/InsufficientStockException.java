package cl.challenge.stock.exception;

public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(Integer available, Integer requested) {
        super(String.format("Insufficient stock. Available %d, Requested: %d", available, requested));
    }

}
