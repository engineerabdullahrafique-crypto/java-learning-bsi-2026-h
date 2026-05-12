package com.ab.data_service.service;

import com.ab.data_service.dto.ItemDto;

import java.util.List;

public interface ItemService {

    List<ItemDto> getAllItems();

    ItemDto getItemById(String itemId);

    ItemDto getItemByUpc(long upc);
}
