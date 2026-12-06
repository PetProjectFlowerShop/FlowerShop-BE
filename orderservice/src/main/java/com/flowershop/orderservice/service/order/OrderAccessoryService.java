package com.flowershop.orderservice.service.order;

import com.flowershop.orderservice.dto.AccessoryItemResp;
import com.flowershop.orderservice.entity.Order;
import com.flowershop.orderservice.entity.OrderAccessory;
import com.flowershop.orderservice.repository.OrderAccessoryRepository;
import com.flowershop.orderservice.service.maper.ItemMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderAccessoryService {
    private final OrderAccessoryRepository orderAccessoryRepository;
    private final ItemMapper itemMapper;

    public void processAndSaveAccessories (List<AccessoryItemResp> accessories, Order order) {
        for (AccessoryItemResp accessory : accessories) {
            saveAccessory(itemMapper.mapAccessoryItemRespToAccessory(accessory, order));
        }
    }

    private void saveAccessory(OrderAccessory orderAccessory) {
        orderAccessoryRepository.save(orderAccessory);
    }
}
