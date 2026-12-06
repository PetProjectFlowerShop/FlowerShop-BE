package com.flowershop.orderservice.service.order;

import com.flowershop.orderservice.dto.BouquetItemResp;
import com.flowershop.orderservice.entity.Order;
import com.flowershop.orderservice.entity.OrderItem;
import com.flowershop.orderservice.repository.OrderItemRepository;
import com.flowershop.orderservice.service.maper.ItemMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderItemService {
    private final OrderItemRepository orderItemRepository;
    private final ItemMapper itemMapper;

    public void saveItem(OrderItem item) {
        orderItemRepository.save(item);
    }

    public void processAndSaveOrderItems(List<BouquetItemResp> bouquets, Order order) {
        for (BouquetItemResp bouquet : bouquets) {
            OrderItem item = itemMapper.mapBouquetItemRespToItem(bouquet, order);
            saveItem(item);
        }
    }
}
