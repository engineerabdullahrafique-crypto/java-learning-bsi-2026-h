package com.ab.data_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "shopping_cart")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShoppingCart {

    @Id
    @Column(name = "cart_id", length = 36)
    private String cartId;

    @Column(name = "item_count", nullable = false)
    private int itemCount;

    @Column(name = "grand_total", nullable = false)
    private double grandTotal;

    @Column(name = "total_discount", nullable = false)
    private double totalDiscount;

}
