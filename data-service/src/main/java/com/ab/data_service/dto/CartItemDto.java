package com.ab.data_service.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemDto {

    private String itemId;
    private int quantity;
    private long upc;
    private String color;
    private double price;
    private double discount;

}
