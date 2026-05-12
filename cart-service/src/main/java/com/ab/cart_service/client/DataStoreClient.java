package com.ab.cart_service.client;

import com.ab.cart_service.dto.ApiResponseDto;
import com.ab.cart_service.dto.CartItemDto;
import com.ab.cart_service.dto.CartResponseDto;
import com.ab.cart_service.dto.ItemResponseDto;
import com.ab.cart_service.exceptions.CartNotFoundException;
import com.ab.cart_service.exceptions.BadRequestException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class DataStoreClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public DataStoreClient(RestTemplate restTemplate,
                           @Value("${dataservice.base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    private <T> T extractData(ResponseEntity<ApiResponseDto> response, Class<T> dataType) {
        Object data = response.getBody().getData();
        // ObjectMapper conversion is automatic if types match, but we'll cast safely.
        return dataType.cast(data);
    }

    private <T> T extractDataList(ResponseEntity<ApiResponseDto> response, ParameterizedTypeReference<T> typeRef) {
        Object data = response.getBody().getData();
        // Since we receive a list, we can rely on Jackson deserialization.
        // We return as-is; the caller's generic type will handle it.
        return (T) data;
    }

    public CartResponseDto saveCart(CartResponseDto cartDto) {
        try {
            String url = baseUrl + "/api/data/carts";
            HttpEntity<CartResponseDto> request = new HttpEntity<>(cartDto);
            ResponseEntity<ApiResponseDto> response = restTemplate.postForEntity(url, request, ApiResponseDto.class);
            return extractData(response, CartResponseDto.class);
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    public CartResponseDto getCart(String cartId) {
        try {
            String url = baseUrl + "/api/data/carts/" + cartId;
            ResponseEntity<ApiResponseDto> response = restTemplate.getForEntity(url, ApiResponseDto.class);
            return extractData(response, CartResponseDto.class);
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    public void updateCart(String cartId, CartResponseDto cartDto) {
        try {
            String url = baseUrl + "/api/data/carts/" + cartId;
            HttpEntity<CartResponseDto> request = new HttpEntity<>(cartDto);
            restTemplate.exchange(url, HttpMethod.PUT, request, ApiResponseDto.class);
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    public void deleteCart(String cartId) {
        try {
            String url = baseUrl + "/api/data/carts/" + cartId;
            restTemplate.delete(url);
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    public void clearCartItems(String cartId) {
        try {
            String url = baseUrl + "/api/data/carts/" + cartId + "/items";
            restTemplate.delete(url);
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    public CartItemDto addItemToCart(String cartId, CartItemDto itemDto) {
        try {
            String url = baseUrl + "/api/data/carts/" + cartId + "/items";
            HttpEntity<CartItemDto> request = new HttpEntity<>(itemDto);
            ResponseEntity<ApiResponseDto> response = restTemplate.postForEntity(url, request, ApiResponseDto.class);
            return extractData(response, CartItemDto.class);
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    public CartItemDto updateCartItem(String cartId, String itemId, CartItemDto itemDto) {
        try {
            String url = baseUrl + "/api/data/carts/" + cartId + "/items/" + itemId;
            HttpEntity<CartItemDto> request = new HttpEntity<>(itemDto);
            ResponseEntity<ApiResponseDto> response = restTemplate.exchange(url, HttpMethod.PUT, request, ApiResponseDto.class);
            return extractData(response, CartItemDto.class);
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    public void removeItemFromCart(String cartId, String itemId) {
        try {
            String url = baseUrl + "/api/data/carts/" + cartId + "/items/" + itemId;
            restTemplate.delete(url);
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    public List<CartItemDto> getCartItems(String cartId) {
        try {
            String url = baseUrl + "/api/data/carts/" + cartId + "/items";
            ResponseEntity<ApiResponseDto> response = restTemplate.getForEntity(url, ApiResponseDto.class);
            return extractDataList(response, new ParameterizedTypeReference<List<CartItemDto>>() {});
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    public ItemResponseDto getItemById(String itemId) {
        try {
            String url = baseUrl + "/api/data/items/" + itemId;
            ResponseEntity<ApiResponseDto> response = restTemplate.getForEntity(url, ApiResponseDto.class);
            return extractData(response, ItemResponseDto.class);
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    public List<ItemResponseDto> getAllItems() {
        try {
            String url = baseUrl + "/api/data/items";
            ResponseEntity<ApiResponseDto> response = restTemplate.getForEntity(url, ApiResponseDto.class);
            return extractDataList(response, new ParameterizedTypeReference<List<ItemResponseDto>>() {});
        } catch (HttpClientErrorException e) {
            throw mapHttpClientException(e);
        }
    }

    private RuntimeException mapHttpClientException(HttpClientErrorException e) {
        if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
            String message = e.getResponseBodyAsString();
            return new CartNotFoundException("Resource not found: " + message);
        } else if (e.getStatusCode() == HttpStatus.BAD_REQUEST) {
            return new BadRequestException("Bad request: " + e.getResponseBodyAsString());
        } else {
            return new RuntimeException("Data service error: " + e.getMessage());
        }
    }
}
