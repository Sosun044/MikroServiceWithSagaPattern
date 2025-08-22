package com.order.service.impl;

import com.order.dto.ItemDto;
import com.order.dto.ItemRequestDto;
import com.order.mapper.ItemMapper;
import com.order.model.Item;
import com.order.repository.ItemRepository;
import com.order.service.IITemService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceImpl implements IITemService {
    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    public ItemServiceImpl(ItemRepository itemRepository, ItemMapper itemMapper) {
        this.itemRepository = itemRepository;
        this.itemMapper = itemMapper;
    }

    @Override
    public ItemDto addItem(ItemRequestDto itemRequestDto) {
        Item item = itemMapper.toEntity(itemRequestDto);
        return itemMapper.toDto(itemRepository.save(item));
    }

    @Override
    public ItemDto getItemById(Long id) {
        Item item = itemRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Item not found"));
        return itemMapper.toDto(item);
    }

    @Override
    public List<ItemDto> getAllItems() {
        List<Item> items = itemRepository.findAll();
        return items.stream().map(itemMapper::toDto).toList();
    }

    @Override
    public ItemDto updateItem(Long id, ItemRequestDto itemRequestDto) {

        Item item = itemRepository.findById(id).orElseThrow(()->new RuntimeException("Item not found"));
        Item newItem = itemMapper.toEntity(itemRequestDto);
        return itemMapper.toDto(itemRepository.save(newItem));
    }

    @Override
    public void deleteItem(Long id) {
        Item item = itemRepository.findById(id).orElseThrow(()->new RuntimeException("Item not found"));
        itemRepository.delete(item);
    }
}
