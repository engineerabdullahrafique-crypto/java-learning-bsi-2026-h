package com.ab.cart_service.cotroller;

import com.ab.cart_service.client.DataStoreClient;
import com.ab.cart_service.dto.ApiResponseDto;
import com.ab.cart_service.dto.ItemResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final DataStoreClient dataStoreClient;

    public ItemController(DataStoreClient dataStoreClient) {
        this.dataStoreClient = dataStoreClient;
    }

    @GetMapping
    public ResponseEntity<ApiResponseDto> getAllItems() {
        List<ItemResponseDto> items = dataStoreClient.getAllItems();
        ApiResponseDto response = new ApiResponseDto(true, "Items retrieved", items);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{itemId}")
    public ResponseEntity<ApiResponseDto> getItemById(@PathVariable String itemId) {
        ItemResponseDto item = dataStoreClient.getItemById(itemId);
        ApiResponseDto response = new ApiResponseDto(true, "Item retrieved", item);
        return ResponseEntity.ok(response);
    }
}