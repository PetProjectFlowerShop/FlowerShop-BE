package com.flowershop.productservice.mapper;

import com.flowershop.productservice.dto.orderservice.BouquetItemResp;
import com.flowershop.productservice.entity.Product;
import com.flowershop.productservice.entity.ProductImage;
import com.flowershop.productservice.entity.WrappingOption;
import org.springframework.stereotype.Service;

@Service
public class BouquetMapper {
    public BouquetItemResp mapBouquetRequestToResponse (Product bouquet, WrappingOption wrapping, int quantity) {
        BouquetItemResp response = new BouquetItemResp(bouquet.getId(), wrapping.getId(), quantity);
        String imagUrl = bouquet.getImages()
            .stream()
                .filter(ProductImage::getIsMain)
                    .map(ProductImage::getImageUrl)
                        .findFirst().get();
        response.setName(bouquet.getName());
        response.setOriginalBouquetPrice(bouquet.getPrice());
        response.setImageUrl(imagUrl);
        response.setDiscountPercent(bouquet.getDiscountPercent());
        response.setWrappingPrice(wrapping.getExtraPrice());
        response.setWrappingName(wrapping.getName());
        return response;
    }
}
