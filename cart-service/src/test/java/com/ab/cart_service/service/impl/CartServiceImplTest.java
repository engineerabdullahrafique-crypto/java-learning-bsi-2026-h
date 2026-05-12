package com.ab.cart_service.service.impl;

import com.ab.cart_service.client.DataStoreClient;
import com.ab.cart_service.dto.*;
import com.ab.cart_service.exceptions.BadRequestException;
import com.ab.cart_service.exceptions.CartNotFoundException;
import com.ab.cart_service.exceptions.ItemNotAvailableException;
import com.ab.cart_service.exceptions.ItemNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CartServiceImplTest {

    @Mock
    private DataStoreClient dataStoreClient;

    @InjectMocks
    private CartServiceImpl cartService;

    private String cartId;
    private String itemId;
    private ItemResponseDto itemResponse;
    private CartItemDto cartItemDto;

    @BeforeEach
    void setUp() {
        cartId = "cart-uuid";
        itemId = "item-uuid";
        itemResponse = new ItemResponseDto(itemId, 100001L, "Red", 19.99, 2.0);
        cartItemDto = new CartItemDto(itemId, 3, 100001L, "Red", 19.99, 2.0);
    }

    @Test
    void createCart_shouldReturnCartWithGeneratedId() {

        CartResponseDto saved = new CartResponseDto("gen-id", 0, 0.0, 0.0, new ArrayList<>());


        when(dataStoreClient.saveCart(any(CartResponseDto.class))).thenReturn(saved);


        CartResponseDto result = cartService.createCart();


        assertNotNull(result.getCartId());
        assertEquals(0, result.getItemCount());
    }

    @Test
    void getCart_shouldReturnCart() {

        CartResponseDto cart = new CartResponseDto(cartId, 1, 19.99, 2.0, List.of(cartItemDto));

        when(dataStoreClient.getCart(cartId)).thenReturn(cart);

        CartResponseDto result = cartService.getCart(cartId);

        assertEquals(cartId, result.getCartId());
    }

    @Test
    void getCart_notFound_shouldThrow() {

        when(dataStoreClient.getCart(cartId)).thenReturn(null);

        assertThrows(CartNotFoundException.class, () -> cartService.getCart(cartId));
    }

    @Test
    void addItemToCart_itemNotAvailable_shouldThrow() {
        AddItemRequestDto request = new AddItemRequestDto(itemId, 2);

        when(dataStoreClient.getItemById(itemId)).thenThrow(new CartNotFoundException("not found"));

        assertThrows(ItemNotAvailableException.class, () -> cartService.addItemToCart(cartId, request));
    }

    @Test
    void addItemToCart_alreadyInCart_shouldThrow() {

        AddItemRequestDto request = new AddItemRequestDto(itemId, 2);


        when(dataStoreClient.getItemById(itemId)).thenReturn(itemResponse);

        List<CartItemDto> existing = List.of(new CartItemDto(itemId, 1, 100001L, "Red", 19.99, 2.0));
        when(dataStoreClient.getCartItems(cartId)).thenReturn(existing);


        assertThrows(BadRequestException.class, () -> cartService.addItemToCart(cartId, request));
    }

    @Test
    void addItemToCart_success_shouldAddAndRecalculate() {

        AddItemRequestDto request = new AddItemRequestDto(itemId, 2);


        when(dataStoreClient.getItemById(itemId)).thenReturn(itemResponse);

        when(dataStoreClient.getCartItems(cartId)).thenReturn(new ArrayList<>());

        when(dataStoreClient.addItemToCart(eq(cartId), any(CartItemDto.class))).thenReturn(cartItemDto);

        List<CartItemDto> afterAdd = List.of(new CartItemDto(itemId, 2, 100001L, "Red", 19.99, 2.0));
//        List<CartItemDto> afterAdd = List.of();
//        when(dataStoreClient.getCartItems(cartId)).thenReturn(afterAdd);
        when(dataStoreClient.getCartItems(cartId))
                .thenReturn(new ArrayList<>())
                .thenReturn(afterAdd);
        doNothing().when(dataStoreClient).updateCart(eq(cartId), any(CartResponseDto.class));

        CartResponseDto result = cartService.addItemToCart(cartId, request);

        assertEquals(2, result.getItemCount());
        assertEquals(39.98, result.getGrandTotal(), 0.001);
        assertEquals(4.0, result.getTotalDiscount(), 0.001);
    }

    @Test
    void updateItemQuantity_itemNotInCart_shouldThrow() {

        UpdateItemRequestDto request = new UpdateItemRequestDto(5);


        when(dataStoreClient.getCartItems(cartId)).thenReturn(new ArrayList<>());


        assertThrows(ItemNotFoundException.class,
                () -> cartService.updateItemQuantity(cartId, itemId, request));
    }

    @Test
    void updateItemQuantity_success_shouldUpdateAndRecalculate() {

        UpdateItemRequestDto request = new UpdateItemRequestDto(5);


        List<CartItemDto> existing = List.of(new CartItemDto(itemId, 2, 100001L, "Red", 19.99, 2.0));
        when(dataStoreClient.getCartItems(cartId)).thenReturn(existing);                                        // for check
        when(dataStoreClient.updateCartItem(eq(cartId), eq(itemId), any(CartItemDto.class)))
                .thenReturn(new CartItemDto(itemId, 5, 100001L, "Red", 19.99, 2.0));   // update return
        List<CartItemDto> afterUpdate = List.of(new CartItemDto(itemId, 5, 100001L, "Red", 19.99, 2.0));
        when(dataStoreClient.getCartItems(cartId)).thenReturn(afterUpdate);                                    // recalculate call
        doNothing().when(dataStoreClient).updateCart(eq(cartId), any(CartResponseDto.class));                 // save totals


        CartResponseDto result = cartService.updateItemQuantity(cartId, itemId, request);


        assertEquals(5, result.getItemCount());
    }

    @Test
    void removeItem_itemNotInCart_shouldThrow() {

        when(dataStoreClient.getCartItems(cartId)).thenReturn(new ArrayList<>());


        assertThrows(ItemNotFoundException.class, () -> cartService.removeItem(cartId, itemId));
    }

    @Test
    void removeItem_success_shouldRemoveAndRecalculate() {

        List<CartItemDto> initial = List.of(cartItemDto);


        when(dataStoreClient.getCartItems(cartId)).thenReturn(initial, new ArrayList<>());  // first call (check), second (recalculate)
        doNothing().when(dataStoreClient).removeItemFromCart(cartId, itemId);
        doNothing().when(dataStoreClient).updateCart(eq(cartId), any(CartResponseDto.class));


        CartResponseDto result = cartService.removeItem(cartId, itemId);


        assertEquals(0, result.getItemCount());
        assertEquals(0.0, result.getGrandTotal());
    }

    @Test
    void emptyCart_shouldClearAndResetTotals() {

        doNothing().when(dataStoreClient).clearCartItems(cartId);
        when(dataStoreClient.getCartItems(cartId)).thenReturn(new ArrayList<>());
        doNothing().when(dataStoreClient).updateCart(eq(cartId), any(CartResponseDto.class));


        CartResponseDto result = cartService.emptyCart(cartId);

        assertEquals(0, result.getItemCount());
        assertEquals(0.0, result.getTotalDiscount());
    }

    @Test
    void deleteCart_shouldCallClient() {

        doNothing().when(dataStoreClient).deleteCart(cartId);

        cartService.deleteCart(cartId);

        verify(dataStoreClient).deleteCart(cartId);
    }
}