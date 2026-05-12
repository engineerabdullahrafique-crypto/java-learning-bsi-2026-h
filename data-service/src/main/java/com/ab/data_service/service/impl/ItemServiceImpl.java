package com.ab.data_service.service.impl;

import com.ab.data_service.dto.ItemDto;
import com.ab.data_service.entity.Item;
import com.ab.data_service.exceptions.ResourceNotFoundException;
import com.ab.data_service.mapper.ItemMapper;
import com.ab.data_service.repository.ItemRepository;
import com.ab.data_service.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Autowired
    public ItemServiceImpl(ItemRepository itemRepository, ItemMapper itemMapper) {
        this.itemRepository = itemRepository;
        this.itemMapper = itemMapper;
    }

    @Override
    public List<ItemDto> getAllItems() {
        List<Item> entities = itemRepository.findAll();
        return itemMapper.toDtoList(entities);
    }

    @Override
    public ItemDto getItemById(String itemId) {
        Item entity = itemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id " + itemId));
        return itemMapper.toDto(entity);
    }

    @Override
    public ItemDto getItemByUpc(long upc) {
        Item entity = itemRepository.findByUpc(upc)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with UPC " + upc));
        return itemMapper.toDto(entity);
    }
}