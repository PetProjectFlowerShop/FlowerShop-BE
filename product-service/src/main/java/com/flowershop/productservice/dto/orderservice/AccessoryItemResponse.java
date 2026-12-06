package com.flowershop.productservice.dto.orderservice;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccessoryItemResponse {
    private long accessoryId;
    private String imageUrl;
    private BigDecimal accessoryUnitPrice;
    private int quantity;
}
