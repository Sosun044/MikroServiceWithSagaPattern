package com.order.controller;

import com.order.dto.ItemDto;
import com.order.dto.ItemRequestDto;

import java.util.List;

public interface ItemController {
    public ItemDto addItem(ItemRequestDto itemRequestDto);
    public ItemDto getItemById(Long id);
    public List<ItemDto> getAllItems();
    public ItemDto updateItem(Long id, ItemRequestDto itemRequestDto);
    public void deleteItem(Long id);
}
