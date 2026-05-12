package com.ab.data_service.controller;

import com.ab.data_service.dto.ApiResponseDto;
import com.ab.data_service.dto.ItemDto;
import com.ab.data_service.service.ItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/data/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public ResponseEntity<ApiResponseDto> getAllItems() {
        List<ItemDto> items = itemService.getAllItems();
        ApiResponseDto response = new ApiResponseDto(true, "Items retrieved", items);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{itemId}")
    public ResponseEntity<ApiResponseDto> getItemById(@PathVariable String itemId) {
        ItemDto item = itemService.getItemById(itemId);
        ApiResponseDto response = new ApiResponseDto(true, "Item retrieved", item);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/upc/{upc}")
    public ResponseEntity<ApiResponseDto> getItemByUpc(@PathVariable long upc) {
        ItemDto item = itemService.getItemByUpc(upc);
        ApiResponseDto response = new ApiResponseDto(true, "Item retrieved", item);
        return ResponseEntity.ok(response);
    }
}