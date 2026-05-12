package com.ab.data_service.mapper;

import com.ab.data_service.dto.CartItemDto;
import com.ab.data_service.dto.ShoppingCartDto;
import com.ab.data_service.entity.CartItem;
import com.ab.data_service.entity.Item;
import com.ab.data_service.entity.ShoppingCart;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartMapper {

    ShoppingCartDto toShoppingCartDto(ShoppingCart entity);

    ShoppingCart toShoppingCartEntity(ShoppingCartDto dto);

    @Mapping(target = "itemId", source = "cartItem.itemId")
    @Mapping(target = "quantity", source = "cartItem.quantity")
    @Mapping(target = "upc", source = "item.upc")
    @Mapping(target = "color", source = "item.color")
    @Mapping(target = "price", source = "item.price")
    @Mapping(target = "discount", source = "item.discount")
    CartItemDto toCartItemDto(CartItem cartItem, Item item);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cartId", source = "cartId")
    @Mapping(target = "itemId", source = "dto.itemId")
    @Mapping(target = "quantity", source = "dto.quantity")
    CartItem toCartItemEntity(String cartId, CartItemDto dto);
}