package com.flowershop.orderservice.exception;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;

@Component
@Slf4j
public class ProductServiceErrorDecoder implements ErrorDecoder {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ErrorDecoder defaultDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        String message = extractMessage(response);

        return switch (response.status()) {
            case 404 -> new NotFoundException(message);
            case 409 -> new InsufficientStockException(message);
            default -> defaultDecoder.decode(methodKey, response);
        };
    }

    private String extractMessage(Response response) {
        if (response.body() == null) {
            return "Product service returned status " + response.status();
        }
        try (InputStream bodyStream = response.body().asInputStream()) {
            JsonNode root = objectMapper.readTree(bodyStream);
            JsonNode messageNode = root.get("message");
            if (messageNode != null && !messageNode.isNull() && !messageNode.asText().isBlank()) {
                return messageNode.asText();
            }
        } catch (IOException e) {
            log.warn("Failed to parse error body from product-service: {}", e.getMessage());
        }
        return "Product service error with status " + response.status();
    }
}

