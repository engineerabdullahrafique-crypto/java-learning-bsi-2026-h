package com.ab.cart_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemResponseDto {

    private String itemId;
    private long upc;
    private String color;
    private double price;
    private double discount;

}