package cl.challenge.stock.exception;

public class RateLimitExceedException extends RuntimeException {
    public RateLimitExceedException() {
        super("Rate limit exceeded. Maximum 10 request per minute allowed.");
    }
}
