package com.flowershop.orderservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecipientDto {
    private boolean anotherRecipient;
    private String name;
    private String phone;
}
