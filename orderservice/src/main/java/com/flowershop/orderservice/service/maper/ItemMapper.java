package com.flowershop.orderservice.service.maper;

import com.flowershop.orderservice.dto.AccessoryItemResp;
import com.flowershop.orderservice.dto.BouquetItemResp;
import com.flowershop.orderservice.dto.OrderAccessoryResponse;
import com.flowershop.orderservice.dto.OrderBouquetResponse;
import com.flowershop.orderservice.entity.Order;
import com.flowershop.orderservice.entity.OrderAccessory;
import com.flowershop.orderservice.entity.OrderItem;
import com.flowershop.orderservice.service.price.PricingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ItemMapper {
    private final PricingService pricingService;

    public OrderItem mapBouquetItemRespToItem(BouquetItemResp bouquetItemResp, Order order) {
        BigDecimal unitPrice = bouquetItemResp.getOriginalBouquetPrice().add(bouquetItemResp.getWrappingPrice());
        return  OrderItem
            .builder()
            .order(order)
            .productId(bouquetItemResp.getProductId())
            .wrappingId(bouquetItemResp.getWrappingId())
            .unitPrice(unitPrice)
            .quantity(bouquetItemResp.getQuantity())
            .totalPrice(unitPrice.multiply(BigDecimal.valueOf(bouquetItemResp.getQuantity())))
            .build();
    }

    public OrderBouquetResponse mapBouquetItemRespToOrderBouquetResponse(BouquetItemResp bouquet) {
        return OrderBouquetResponse.builder()
            .id(bouquet.getProductId())
            .imageUrl(bouquet.getImageUrl())
            .name(bouquet.getName())
            .quantity(bouquet.getQuantity())
            .wrapping(bouquet.getWrappingName())
            .unitPrice(bouquet.getOriginalBouquetPrice())
            .wrappingPrice(bouquet.getWrappingPrice())
            .totalOriginalPrice(pricingService.calculateTotalPriceForBouquetItem(bouquet))
            .totalDiscountedPrice(pricingService.calculateTotalDiscountedBouquetItemPrice(bouquet))
            .discountPercent(bouquet.getDiscountPercent())
            .build();
    }

    public OrderAccessory mapAccessoryItemRespToAccessory(AccessoryItemResp accessoryItemResp, Order order) {
        return OrderAccessory.builder()
            .order(order)
            .accessoryId(accessoryItemResp.getAccessoryId())
            .unitPrice(accessoryItemResp.getAccessoryUnitPrice())
            .quantity(accessoryItemResp.getQuantity())
            .totalPrice(pricingService.calculateTotalPriceForAccessoryItem(accessoryItemResp))
            .build();

    }

    public OrderAccessoryResponse mapAccessoryItemRespToOrderAccessoryResp(AccessoryItemResp accessory) {
        return OrderAccessoryResponse.builder()
            .id(accessory.getAccessoryId())
            .url(accessory.getImageUrl())
            .unitPrice(accessory.getAccessoryUnitPrice())
            .totalPrice(pricingService.calculateTotalPriceForAccessoryItem(accessory))
            .quantity(accessory.getQuantity())
            .build();
    }
}
