package com.flowershop.orderservice.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class OrderBouquetResponse {
    private long id;
    private String imageUrl;
    private String name;
    private int quantity;
    private String wrapping;
    private BigDecimal unitPrice;
    private BigDecimal wrappingPrice;
    private BigDecimal totalOriginalPrice;
    private BigDecimal totalDiscountedPrice;
    private int discountPercent;
}
