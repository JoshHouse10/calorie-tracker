package com.mealPlanner.app.controller;

import com.mealPlanner.app.dto.ItemDto;
import com.mealPlanner.app.entity.Item;
import com.mealPlanner.app.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("/api/item")
@RequiredArgsConstructor
public class ItemController {
    @Autowired
    private ItemService itemService;

    @GetMapping("id/{id}")
    public ItemDto getItemById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }

    @GetMapping("barcode/{barcode}")
    public ItemDto getItemByBarcode(@PathVariable String barcode){
        return itemService.getItemByBarcode(barcode);
    }

    @GetMapping("name/{name}")
    public List<ItemDto> getItemsByName(@PathVariable String name){
        return itemService.getItemsByName(name);
    }

    @GetMapping("brand/{brand}")
    public List<ItemDto> getItemsByBrand(@PathVariable String brand){
        return itemService.getItemsByBrand(brand);
    }

    @PostMapping
    public ItemDto addItem(ItemDto itemDto){
        return itemService.addItem(itemDto);
    }

    @PutMapping public ItemDto updateItem(ItemDto itemDto){
        return itemService.updateItem(itemDto);
    }

}
