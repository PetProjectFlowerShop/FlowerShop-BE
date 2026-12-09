package com.flowershop.orderservice.service.price;

import com.flowershop.orderservice.dto.*;

import java.math.BigDecimal;
import java.util.List;

public interface PricingService {
    /**
     * я не менял коммкнт, но изменил метод, простите
     * Calculates total price for all items in the order.
     *
     * @param items list of ordered products and their quantities
     * @return subtotal amount
     */
    BigDecimal calculateSubtotalDiscounted(List<OrderBouquetResponse> bouquets, List<OrderAccessoryResponse> accessories);

    /**
     * Calculates delivery cost based on shipping type and address.
     *
     * @param delivery delivery details provided by the customer
     * @return shipping fee amount
     */
    BigDecimal calculateShippingFee(DeliveryDto delivery);

    BigDecimal calculateTotalAmount (BigDecimal subtotal,
                                     BigDecimal shipping, BigDecimal promoDiscount);

    BigDecimal calculateSubtotalOriginal(List<OrderBouquetResponse> bouquets, List<OrderAccessoryResponse> accessories);


    BigDecimal calculateTotalPriceForBouquetItem(BouquetItemResp bouquet);

    BigDecimal calculateTotalPriceForAccessoryItem(AccessoryItemResp accessory);

    BigDecimal calculateTotalDiscountedBouquetItemPrice(BouquetItemResp bouquet);
}
