package com.flowershop.orderservice.service.price;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PromoCodeServiceImpl implements PromoCodeService {
    @Value("${app.discount.promo}")
    private String promoCode;

    public BigDecimal calculatePromoDiscount(String inputPromoCode, BigDecimal subtotal) {
        return inputPromoCode != null && inputPromoCode.equals(promoCode)
            ? subtotal.multiply(BigDecimal.valueOf(0.1))
            : BigDecimal.ZERO;
    }
}
