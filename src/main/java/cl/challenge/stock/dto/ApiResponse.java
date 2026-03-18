package cl.challenge.stock.dto;

import org.springframework.http.HttpStatus;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Getter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "statusCode", "status", "message", "data", "errors" })
@Getter
public class ApiResponse<T> {

    private int statusCode;
    private String status;
    private String message;
    private T data;
    private Object errors;

    private ApiResponse(int statusCode, String status, String message, T data, Object errors) {
        this.statusCode = statusCode;
        this.status = status;
        this.message = message;
        this.data = data;
        this.errors = errors;
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<T>(HttpStatus.OK.value(), "success", message, data, null);
    }

    public static <T> ApiResponse<T> success(String message) {
        return success(message, null);
    }

    public static <T> ApiResponse<T> error(HttpStatus status, String message, Object errors) {
        return new ApiResponse<>(
                status.value(),
                "error",
                message,
                null,
                errors);
    }

    public static <T> ApiResponse<T> error(HttpStatus status, String message) {
        return error(status, message, null);
    }

}
