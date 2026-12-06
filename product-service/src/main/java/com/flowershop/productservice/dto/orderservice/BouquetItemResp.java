package com.flowershop.productservice.dto.orderservice;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BouquetItemResp {
    private long productId;
    private String imageUrl;
    private String name;
    private BigDecimal originalBouquetPrice;
    private int discountPercent;

    private long wrappingId;
    private  String wrappingName;
    private BigDecimal wrappingPrice;

    private int quantity;

    public BouquetItemResp(long productId, long wrappingId, int quantity) {
        this.productId = productId;
        this.wrappingId = wrappingId;
        this.quantity = quantity;
    }

}
