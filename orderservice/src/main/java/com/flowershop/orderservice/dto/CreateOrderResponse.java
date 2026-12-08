package com.flowershop.orderservice.dto;

import com.flowershop.orderservice.entity.OrderStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Builder
public class CreateOrderResponse {
    private long orderId;
    private OrderStatus status;
    private BigDecimal subTotalOriginalAmount;
    private BigDecimal subTotalDiscountedAmount;
    private BigDecimal discountPromoAmount;
    private BigDecimal shippingAmount;
    private BigDecimal totalAmount;

    private CustomerDto customer;
    private RecipientDto recipient;
    private DeliveryDto delivery;

    private List<OrderBouquetResponse> bouquets;
    private List<OrderAccessoryResponse> accessories;
}
