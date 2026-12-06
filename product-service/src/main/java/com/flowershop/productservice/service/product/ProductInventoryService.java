package com.flowershop.productservice.service.product;

import com.flowershop.productservice.dto.orderservice.BouquetItemRequest;
import com.flowershop.productservice.dto.orderservice.BouquetItemResp;
import com.flowershop.productservice.entity.Product;
import com.flowershop.productservice.entity.WrappingOption;
import com.flowershop.productservice.mapper.BouquetMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductInventoryService {
    private final ProductServiceImpl productService;
    private final WrappingOptionService wrappingOptionService;
    private final BouquetMapper mapper;

    @Transactional
    public List<BouquetItemResp> getProductsPrices (List<BouquetItemRequest> items) {
        List<BouquetItemResp> response = new ArrayList<>();
        for (BouquetItemRequest item : items) {
            Product product = productService.getProductByIdForOrderService(item.getProductId());
            WrappingOption wrapping = wrappingOptionService.getWrappingById(item.getWrappingId());
            BouquetItemResp itemResp = mapper.mapBouquetRequestToResponse(product, wrapping, item.getQuantity());
            productService.updateProductQuantity(product, item.getQuantity());
            response.add(itemResp);
        }
        return response;
    }

}
