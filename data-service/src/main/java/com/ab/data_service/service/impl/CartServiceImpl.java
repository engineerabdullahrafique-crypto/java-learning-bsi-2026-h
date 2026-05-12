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
import com.ab.data_service.service.CartService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    private final ShoppingCartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ItemRepository itemRepository;
    private final CartMapper cartMapper;

    public CartServiceImpl(ShoppingCartRepository cartRepository,
                               CartItemRepository cartItemRepository,
                               ItemRepository itemRepository,
                               CartMapper cartMapper) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.itemRepository = itemRepository;
        this.cartMapper = cartMapper;
    }

    @Override
    public ShoppingCartDto saveCart(ShoppingCartDto cartDto) {
        ShoppingCart entity = cartMapper.toShoppingCartEntity(cartDto);
        ShoppingCart savedEntity = cartRepository.save(entity);
        return cartMapper.toShoppingCartDto(savedEntity);
    }

    @Override
    public ShoppingCartDto getCart(String cartId) {
        ShoppingCart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found with id " + cartId));

        List<CartItem> cartItems = cartItemRepository.findByCartId(cartId);
        List<CartItemDto> itemDtos = new ArrayList<>();
        for (CartItem ci : cartItems) {
            Item item = itemRepository.findById(ci.getItemId())
                    .orElseThrow(() -> new ResourceNotFoundException("Item not found: " + ci.getItemId()));
            itemDtos.add(cartMapper.toCartItemDto(ci, item));
        }
        ShoppingCartDto dto = cartMapper.toShoppingCartDto(cart);
        dto.setItems(itemDtos);
        return dto;
    }

    @Override
    public void updateCart(String cartId, ShoppingCartDto cartDto) {
        ShoppingCart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found with id " + cartId));
        cart.setItemCount(cartDto.getItemCount());
        cart.setGrandTotal(cartDto.getGrandTotal());
        cart.setTotalDiscount(cartDto.getTotalDiscount());
        cartRepository.save(cart);
    }

    @Override
    public void deleteCart(String cartId) {
        if (!cartRepository.existsById(cartId)) {
            throw new ResourceNotFoundException("Cart not found with id " + cartId);
        }
        cartItemRepository.deleteByCartId(cartId);
        cartRepository.deleteById(cartId);
    }

    @Override
    public void clearCartItems(String cartId) {
        if (!cartRepository.existsById(cartId)) {
            throw new ResourceNotFoundException("Cart not found with id " + cartId);
        }
        cartItemRepository.deleteByCartId(cartId);
    }

    @Override
    public CartItemDto addItemToCart(String cartId, CartItemDto cartItemDto) {
        if (!cartRepository.existsById(cartId)) {
            throw new ResourceNotFoundException("Cart not found with id " + cartId);
        }
//        CartItem entity = new CartItem(cartItemDto.getItemId(), cartItemDto.getQuantity());
        CartItem entity = cartMapper.toCartItemEntity(cartId, cartItemDto);
        CartItem saved = cartItemRepository.save(entity);
        Item item = itemRepository.findById(saved.getItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Item not found: " + saved.getItemId()));
        return cartMapper.toCartItemDto(saved, item);
    }

    @Override
    public CartItemDto updateCartItem(String cartId, String itemId, CartItemDto cartItemDto) {
        CartItem cartItem = cartItemRepository.findByCartIdAndItemId(cartId, itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        cartItem.setQuantity(cartItemDto.getQuantity());
        CartItem saved = cartItemRepository.save(cartItem);
        Item item = itemRepository.findById(saved.getItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Item not found: " + saved.getItemId()));
        return cartMapper.toCartItemDto(saved, item);
    }

    @Override
    public void removeItemFromCart(String cartId, String itemId) {
        CartItem cartItem = cartItemRepository.findByCartIdAndItemId(cartId, itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        cartItemRepository.delete(cartItem);
    }

    @Override
    public List<CartItemDto> getCartItems(String cartId) {
        if (!cartRepository.existsById(cartId)) {
            throw new ResourceNotFoundException("Cart not found with id " + cartId);
        }
        List<CartItem> cartItems = cartItemRepository.findByCartId(cartId);
        List<CartItemDto> result = new ArrayList<>();
        for (CartItem ci : cartItems) {
            Item item = itemRepository.findById(ci.getItemId())
                    .orElseThrow(() -> new ResourceNotFoundException("Item not found: " + ci.getItemId()));
            result.add(cartMapper.toCartItemDto(ci, item));
        }
        return result;
    }
}
