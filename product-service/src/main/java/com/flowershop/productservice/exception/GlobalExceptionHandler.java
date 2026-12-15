package com.flowershop.productservice.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.web.firewall.RequestRejectedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 400 Bad Request
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(
        MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage()));

        ex.getBindingResult().getGlobalErrors().forEach(error ->
            errors.put(error.getObjectName(), error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(
            prepareErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Validation Failed",
                errors
            )
        );
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Map<String, Object>> handleMissingParams(
        MissingServletRequestParameterException ex) {

        Map<String, Object> details = new HashMap<>();
        details.put("requiredParameter", ex.getParameterName());
        details.put("expectedType", ex.getParameterType());

        return ResponseEntity.badRequest().body(
            prepareErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Missing Request Parameter",
                details
            )
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(
        IllegalArgumentException ex) {

        return ResponseEntity.badRequest().body(
            prepareErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Invalid Argument",
                ex.getMessage()
            )
        );
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> handleTypeMismatchException(
        MethodArgumentTypeMismatchException ex) {

        String message = String.format(
            "Failed to convert property '%s' with value '%s' to required type '%s'.",
            ex.getName(),
            ex.getValue(),
            ex.getRequiredType() != null
                ? ex.getRequiredType().getSimpleName()
                : "unknown"
        );

        return ResponseEntity.badRequest().body(
            prepareErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Type Mismatch",
                message
            )
        );
    }

    @ExceptionHandler(MissingPathVariableException.class)
    public ResponseEntity<Map<String, Object>> handleMissingPathVariable(
        MissingPathVariableException ex) {

        return ResponseEntity.badRequest().body(
            prepareErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Missing Path Variable",
                ex.getMessage()
            )
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleHttpMessageNotReadable(
        HttpMessageNotReadableException ex) {

        return ResponseEntity.badRequest().body(
            prepareErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Malformed Request Body",
                ex.getMessage()
            )
        );
    }

    @ExceptionHandler(RequestRejectedException.class)
    public ResponseEntity<Map<String, Object>> handleRequestRejected(
        RequestRejectedException ex) {

        return ResponseEntity.badRequest().body(
            prepareErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Invalid Request Parameters",
                ex.getMessage()
            )
        );
    }

    // 401 / 403 Unauthorized / Forbidden
    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<Map<String, Object>> handleAuthorizationDeniedException(
        AuthorizationDeniedException ex) {

        log.warn("Access denied: {}", ex.getMessage());

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
            prepareErrorResponse(
                HttpStatus.FORBIDDEN,
                "Forbidden",
                "Access denied"
            )
        );
    }

    // 404 Not Found
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFoundException(
        NotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
            prepareErrorResponse(
                HttpStatus.NOT_FOUND,
                "Not Found",
                ex.getMessage()
            )
        );
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNoResourceFound(
        NoResourceFoundException ex) {

        String message = "The requested path '" +
            ex.getResourcePath() +
            "' was not found on this server";

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
            prepareErrorResponse(
                HttpStatus.NOT_FOUND,
                "Resource Not Found",
                message
            )
        );
    }

    // 409 Conflict
    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<Map<String, Object>> handleInsufficientStockException(
        InsufficientStockException ex) {

        return ResponseEntity.status(HttpStatus.CONFLICT).body(
            prepareErrorResponse(
                HttpStatus.CONFLICT,
                "Insufficient Stock",
                ex.getMessage()
            )
        );
    }

    // 405 Method Not Allowed
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, Object>> handleMethodNotSupported(
        HttpRequestMethodNotSupportedException ex) {

        Map<String, Object> details = new HashMap<>();
        details.put("method", ex.getMethod());

        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(
            prepareErrorResponse(
                HttpStatus.METHOD_NOT_ALLOWED,
                "Method Not Allowed",
                details
            )
        );
    }

    // 500 Internal Server Error
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleAll(Exception ex) {
        log.error("Internal server error caught: ", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
            prepareErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                "An unexpected error occurred"
            )
        );
    }

    // Common Error Response
    private Map<String, Object> prepareErrorResponse(
        HttpStatus status,
        String error,
        Object message) {

        Map<String, Object> response = new HashMap<>();

        response.put("timestamp", LocalDateTime.now());
        response.put("status", status.value());
        response.put("error", error);
        response.put("message", message);

        return response;
    }
}
