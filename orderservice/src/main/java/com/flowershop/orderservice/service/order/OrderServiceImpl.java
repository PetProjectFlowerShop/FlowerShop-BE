package com.flowershop.orderservice.service.order;

import com.flowershop.orderservice.dto.*;
import com.flowershop.orderservice.entity.*;
import com.flowershop.orderservice.repository.OrderRepository;
import com.flowershop.orderservice.service.maper.ItemMapper;
import com.flowershop.orderservice.service.maper.OrderMapper;
import com.flowershop.orderservice.service.price.PricingService;
import com.flowershop.orderservice.service.price.PromoCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final DeliveryService deliveryService;
    private final OrderRepository orderRepository;
    private final OrderItemService orderItemService;
    private final PricingService pricingService;
    private final PromoCodeService promoCodeService;
    private final ProductServiceClient productServiceClient;
    private final OrderAccessoryService orderAccessoryService;
    private final OrderMapper orderMapper;
    private final ItemMapper itemMapper;

    @Override
    @Transactional
    public CreateOrderResponse createOrder(CreateOrderRequest request) {
        List<BouquetItemResp> bouquetItemResps = getBouquetsInfo(request.getBouquetList());
        List<AccessoryItemResp> accessoryItemResps = getAccessoriesInfo(request.getAccessoryList());

        List<OrderBouquetResponse> bouquets = prepareOrderBouquetResponses(bouquetItemResps);
        List<OrderAccessoryResponse> accessories = prepareOrderAccessoryResponses(accessoryItemResps);

        BigDecimal subtotalDiscountedAmount = pricingService.calculateSubtotalDiscounted(bouquets, accessories);
        BigDecimal subtotalOriginalAmount = pricingService.calculateSubtotalOriginal(bouquets, accessories);
        BigDecimal shippingAmount = pricingService.calculateShippingFee(request.getDelivery());
        BigDecimal promoDiscount = promoCodeService.calculatePromoDiscount(request.getPromoCode(), subtotalDiscountedAmount);
        BigDecimal totalAmount = pricingService.calculateTotalAmount(subtotalDiscountedAmount, shippingAmount, promoDiscount);
        Order order = orderMapper.mapCreateRequestToOrder(request, subtotalDiscountedAmount, promoDiscount, shippingAmount, totalAmount);

        orderRepository.save(order);
        deliveryService.saveDelivery(request.getDelivery(), order);
        orderItemService.processAndSaveOrderItems(bouquetItemResps, order);
        orderAccessoryService.processAndSaveAccessories(accessoryItemResps, order);

        return orderMapper.mapOrderToOrderResponse(order, subtotalOriginalAmount, request.getRecipient(),
            request.getCustomer(), request.getDelivery(), bouquets, accessories);
    }

    private List<BouquetItemResp> getBouquetsInfo(List<OrderBouquetRequest> items) {
        return productServiceClient.checkAndGetProductPrices(items);
    }


    private List<AccessoryItemResp> getAccessoriesInfo(List<OrderAccessoryRequest> items) {
        return productServiceClient.checkAndGetAccessoryPrices(items);
    }

    private List<OrderBouquetResponse> prepareOrderBouquetResponses(List<BouquetItemResp> bouquetItemResps) {
        return bouquetItemResps.stream()
            .map(itemMapper::mapBouquetItemRespToOrderBouquetResponse)
            .toList();
    }

    private List<OrderAccessoryResponse> prepareOrderAccessoryResponses(List<AccessoryItemResp> accessoryItemResps) {
        return accessoryItemResps.stream()
            .map(itemMapper::mapAccessoryItemRespToOrderAccessoryResp)
            .toList();
    }
}
