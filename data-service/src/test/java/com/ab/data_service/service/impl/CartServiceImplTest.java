package com.ab.data_service.service.impl;

import com.ab.data_service.dto.CartItemDto;
import com.ab.data_service.dto.ShoppingCartDto;
import com.ab.data_service.entity.CartItem;
import com.ab.data_service.entity.Item;
import com.ab.data_service.entity.ShoppingCart;
import com.ab.data_service.exceptions.ResourceNotFoundException;
import com.ab.data_service.mapper.CartMapper;
import com.ab.data_service.repository.CartItemRepository;
import com.ab.data_service.repository.ItemRepository;
import com.ab.data_service.repository.ShoppingCartRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CartDataServiceImplTest {

    @Mock
    private ShoppingCartRepository cartRepository;
    @Mock
    private CartItemRepository cartItemRepository;
    @Mock
    private ItemRepository itemRepository;
    @Mock
    private CartMapper cartMapper;

    @InjectMocks
    private CartServiceImpl cartDataService;

    private String cartId;
    private ShoppingCartDto cartDto;
    private ShoppingCart cartEntity;
    private CartItemDto itemDto;
    private CartItem cartItemEntity;
    private Item itemEntity;

    @BeforeEach
    void setUp() {
        cartId = "cart-uuid";
        cartDto = new ShoppingCartDto(cartId, 0, 0.0, 0.0, List.of());
        cartEntity = new ShoppingCart(cartId, 0, 0.0, 0.0);
        itemDto = new CartItemDto("item-uuid", 2, 100001L, "Red", 19.99, 0.0);
        cartItemEntity = new CartItem(null, cartId, "item-uuid", 2);
        cartItemEntity.setId(1L);
        itemEntity = new Item("item-uuid", 100001L, "Red", 19.99, 0.0);
    }

    @Test
    void saveCart_shouldReturnSavedCart() {
        when(cartMapper.toShoppingCartEntity(cartDto)).thenReturn(cartEntity);
        when(cartRepository.save(cartEntity)).thenReturn(cartEntity);
        when(cartMapper.toShoppingCartDto(cartEntity)).thenReturn(cartDto);

        ShoppingCartDto result = cartDataService.saveCart(cartDto);

        assertNotNull(result);
        assertEquals(cartId, result.getCartId());
        verify(cartRepository).save(cartEntity);
    }

    @Test
    void getCart_shouldReturnCartWithItems() {
        when(cartRepository.findById(cartId)).thenReturn(Optional.of(cartEntity));
        when(cartItemRepository.findByCartId(cartId)).thenReturn(List.of(cartItemEntity));
        when(itemRepository.findById("item-uuid")).thenReturn(Optional.of(itemEntity));
        when(cartMapper.toCartItemDto(cartItemEntity, itemEntity)).thenReturn(itemDto);
        when(cartMapper.toShoppingCartDto(cartEntity)).thenReturn(cartDto);

        ShoppingCartDto result = cartDataService.getCart(cartId);

        assertEquals(1, result.getItems().size());
        verify(cartItemRepository).findByCartId(cartId);
    }

    @Test
    void getCart_cartNotFound_shouldThrow() {
        when(cartRepository.findById(cartId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> cartDataService.getCart(cartId));
    }

    @Test
    void updateCart_shouldUpdateFields() {
        ShoppingCartDto updatedDto = new ShoppingCartDto(cartId, 3, 59.97, 6.0, null);

        when(cartRepository.findById(cartId)).thenReturn(Optional.of(cartEntity));

        cartDataService.updateCart(cartId, updatedDto);

        assertEquals(3, cartEntity.getItemCount());
        assertEquals(59.97, cartEntity.getGrandTotal());
        verify(cartRepository).save(cartEntity);
    }

    @Test
    void updateCart_cartNotFound_shouldThrow() {
        when(cartRepository.findById(cartId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> cartDataService.updateCart(cartId, cartDto));
    }

    @Test
    void deleteCart_shouldRemoveItemsAndCart() {
        when(cartRepository.existsById(cartId)).thenReturn(true);

        cartDataService.deleteCart(cartId);

        verify(cartItemRepository).deleteByCartId(cartId);
        verify(cartRepository).deleteById(cartId);
    }

    @Test
    void deleteCart_notFound_shouldThrow() {
        when(cartRepository.existsById(cartId)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> cartDataService.deleteCart(cartId));
    }

    @Test
    void clearCartItems_shouldRemoveAllItems() {
        when(cartRepository.existsById(cartId)).thenReturn(true);

        cartDataService.clearCartItems(cartId);

        verify(cartItemRepository).deleteByCartId(cartId);
    }

    @Test
    void clearCartItems_cartNotFound_shouldThrow() {
        when(cartRepository.existsById(cartId)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> cartDataService.clearCartItems(cartId));
    }

    /*@Test
    void addItemToCart_shouldReturnItemDto() {
        when(cartRepository.existsById(cartId)).thenReturn(true);
        when(cartItemRepository.save(any(CartItem.class))).thenReturn(cartItemEntity);
        when(itemRepository.findById("item-uuid")).thenReturn(Optional.of(itemEntity));
        when(cartMapper.toCartItemDto(cartItemEntity, itemEntity)).thenReturn(itemDto);

        CartItemDto result = cartDataService.addItemToCart(cartId, itemDto);

        assertNotNull(result);
        assertEquals(2, result.getQuantity());
    }*/
    // v2
    /*@Test
    void addItemToCart_shouldReturnItemDto() {
        when(cartRepository.existsById(cartId)).thenReturn(true);
        when(cartMapper.toCartItemEntity(itemDto)).thenReturn(cartItemEntity);

        when(cartItemRepository.save(any(CartItem.class))).thenReturn(cartItemEntity);
        when(itemRepository.findById("item-uuid")).thenReturn(Optional.of(itemEntity));
        when(cartMapper.toCartItemDto(cartItemEntity, itemEntity)).thenReturn(itemDto);

        CartItemDto result = cartDataService.addItemToCart(cartId, itemDto);

        assertNotNull(result);
        assertEquals(2, result.getQuantity());
    }*/


    @Test
    void addItemToCart_cartNotFound_shouldThrow() {
        when(cartRepository.existsById(cartId)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> cartDataService.addItemToCart(cartId, itemDto));
    }

    @Test
    void updateCartItem_shouldUpdateQuantity() {
        CartItemDto updatedDto = new CartItemDto("item-uuid", 5, 0, null, 0, 0);
        when(cartItemRepository.findByCartIdAndItemId(cartId, "item-uuid")).thenReturn(Optional.of(cartItemEntity));
        when(cartItemRepository.save(cartItemEntity)).thenReturn(cartItemEntity);
        when(itemRepository.findById("item-uuid")).thenReturn(Optional.of(itemEntity));
        when(cartMapper.toCartItemDto(cartItemEntity, itemEntity)).thenReturn(
                new CartItemDto("item-uuid", 5, 100001L, "Red", 19.99, 0.0));

        CartItemDto result = cartDataService.updateCartItem(cartId, "item-uuid", updatedDto);

        assertEquals(5, result.getQuantity());
    }

    @Test
    void updateCartItem_notFound_shouldThrow() {
        when(cartItemRepository.findByCartIdAndItemId(cartId, "item-uuid")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> cartDataService.updateCartItem(cartId, "item-uuid", itemDto));
    }

    @Test
    void removeItemFromCart_shouldDelete() {
        when(cartItemRepository.findByCartIdAndItemId(cartId, "item-uuid")).thenReturn(Optional.of(cartItemEntity));

        cartDataService.removeItemFromCart(cartId, "item-uuid");

        verify(cartItemRepository).delete(cartItemEntity);
    }

    @Test
    void removeItemFromCart_notFound_shouldThrow() {
        when(cartItemRepository.findByCartIdAndItemId(cartId, "item-uuid")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> cartDataService.removeItemFromCart(cartId, "item-uuid"));
    }

    @Test
    void getCartItems_shouldReturnList() {
        when(cartRepository.existsById(cartId)).thenReturn(true);
        when(cartItemRepository.findByCartId(cartId)).thenReturn(List.of(cartItemEntity));
        when(itemRepository.findById("item-uuid")).thenReturn(Optional.of(itemEntity));
        when(cartMapper.toCartItemDto(cartItemEntity, itemEntity)).thenReturn(itemDto);

        List<CartItemDto> items = cartDataService.getCartItems(cartId);

        assertEquals(1, items.size());
    }

    @Test
    void getCartItems_cartNotFound_shouldThrow() {
        when(cartRepository.existsById(cartId)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> cartDataService.getCartItems(cartId));
    }
}