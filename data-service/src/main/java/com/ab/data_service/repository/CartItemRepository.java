package com.ab.data_service.repository;

import com.ab.data_service.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByCartId(String cartId);

    Optional<CartItem> findByCartIdAndItemId(String cartId, String itemId);

    void deleteByCartId(String cartId);
}