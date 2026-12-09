package com.flowershop.orderservice.config;

import com.flowershop.orderservice.exception.ProductServiceErrorDecoder;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;

public class ProductFeignConfig {

    @Bean
    public ErrorDecoder errorDecoder(ProductServiceErrorDecoder decoder) {
        return decoder;
    }
}

