package com.flowershop.orderservice.service.price;

import com.flowershop.orderservice.dto.*;
import com.flowershop.orderservice.entity.DeliveryType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PricingServiceImpl implements PricingService {
    @Override
    public BigDecimal calculateSubtotalDiscounted(List<OrderBouquetResponse> bouquets, List<OrderAccessoryResponse> accessories) {
        BigDecimal res = BigDecimal.ZERO;
        for (OrderBouquetResponse bouquet : bouquets) {
            res = res.add(bouquet.getTotalDiscountedPrice());
        }
        for (OrderAccessoryResponse accessory : accessories) {
            res = res.add(accessory.getTotalPrice());
        }
        return res;
    }

    @Override
    public BigDecimal calculateSubtotalOriginal(List<OrderBouquetResponse> bouquets, List<OrderAccessoryResponse> accessories) {
        BigDecimal res = BigDecimal.ZERO;
        for (OrderBouquetResponse bouquet : bouquets) {
            res = res.add(bouquet.getTotalOriginalPrice());
        }
        for (OrderAccessoryResponse accessory : accessories) {
            res = res.add(accessory.getTotalPrice());
        }
        return res;
    }

    @Override
    public BigDecimal calculateShippingFee(DeliveryDto delivery) {
        return delivery.getType() == DeliveryType.COURIER ? BigDecimal.valueOf(5) : BigDecimal.ZERO;
    }

    @Override
    public BigDecimal calculateTotalAmount (BigDecimal subtotal,
                                            BigDecimal shipping, BigDecimal promoDiscount) {
        return subtotal.subtract(promoDiscount).add(shipping);
    }

    @Override
    public BigDecimal calculateTotalPriceForBouquetItem(BouquetItemResp bouquet) {

        return bouquet.getOriginalBouquetPrice().add(bouquet.getWrappingPrice()).multiply(BigDecimal.valueOf(bouquet.getQuantity()));
    }

    @Override
    public BigDecimal calculateTotalPriceForAccessoryItem(AccessoryItemResp accessory){
        return accessory.getAccessoryUnitPrice().multiply(BigDecimal.valueOf(accessory.getQuantity()));
    }

    @Override
    public BigDecimal calculateTotalDiscountedBouquetItemPrice(BouquetItemResp bouquet) {
        return bouquet.getOriginalBouquetPrice()
            .multiply(BigDecimal.valueOf(bouquet.getQuantity()))
            .multiply(BigDecimal.valueOf(1D - bouquet.getDiscountPercent()/100D))
            .add(bouquet.getWrappingPrice());
    }
}
