package com.flowershop.orderservice.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class OrderAccessoryResponse {
    private long id;
    private String url;
    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal totalPrice;
}
