package com.flowershop.orderservice.service.order;

import com.flowershop.orderservice.dto.DeliveryDto;
import com.flowershop.orderservice.entity.Order;
import com.flowershop.orderservice.repository.DeliveryRepository;
import com.flowershop.orderservice.service.maper.DeliveryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeliveryService {
    private final DeliveryRepository deliveryRepository;
    private final DeliveryMapper deliveryMapper;

    public void saveDelivery (DeliveryDto deliveryDto, Order order) {
        deliveryRepository.save(deliveryMapper.mapDeliveryDtotoDelivery(deliveryDto, order));
    }
}
