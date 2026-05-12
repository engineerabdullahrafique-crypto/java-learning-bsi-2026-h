package com.ab.data_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "item")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Item {

    @Id
    @Column(name = "item_id")
    private String itemId;

    @Column(nullable = false, unique = true)
    private long upc;

    @Column(nullable = false)
    private String color;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private double discount;

}