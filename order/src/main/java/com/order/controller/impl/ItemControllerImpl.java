package com.order.controller.impl;

import com.order.controller.ItemController;
import com.order.dto.ItemDto;
import com.order.dto.ItemRequestDto;
import com.order.service.IITemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("rest/api/item")
public class ItemControllerImpl implements ItemController {
    private final IITemService iiTemService;

    public ItemControllerImpl(IITemService iiTemService) {
        this.iiTemService = iiTemService;
    }

    @PostMapping("/add")
    @Override
    public ItemDto addItem(@RequestBody ItemRequestDto itemRequestDto) {
        return iiTemService.addItem(itemRequestDto);
    }
    @GetMapping("/find/{id}")
    @Override
    public ItemDto getItemById(@PathVariable Long id) {
        return iiTemService.getItemById(id);
    }
    @GetMapping("/find-all")
    @Override
    public List<ItemDto> getAllItems() {
        return iiTemService.getAllItems();
    }
    @PutMapping("/update/{id}")
    @Override
    public ItemDto updateItem(@PathVariable Long id,@RequestBody ItemRequestDto itemRequestDto) {
        return iiTemService.updateItem(id, itemRequestDto);
    }
    @DeleteMapping("/delete/{id}")
    @Override
    public void deleteItem(Long id) {
        iiTemService.deleteItem(id);
    }
}
