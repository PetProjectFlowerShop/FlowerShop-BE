package com.flowershop.orderservice.dto;

import com.flowershop.orderservice.entity.DeliveryType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeliveryDto {
    @NotNull(message = "Delivery type is required")
    private DeliveryType type;
    @NotBlank(message = "City is required")
    private String city;
    @NotBlank(message = "Street is required")
    private String street;
    @NotBlank(message = "Building number is required")
    private String buildingNumber;
    private String entranceNumber;
    private String apartmentNumber;
    private String pickupStoreAddress;

    @NotBlank(message = "Delivery date is required")
    private String deliveryDate;
    @NotBlank(message = "Delivery time slot is required")
    private String deliveryTimeSlot;

    private String deliveryComment;
}
