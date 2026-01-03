package com.mealPlanner.app.service;

import com.mealPlanner.app.dto.ItemDto;
import com.mealPlanner.app.entity.Item;
import com.mealPlanner.app.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service

@RequiredArgsConstructor
public class ItemService {

    private ItemRepository itemRepository;

    public ItemDto getItemById(Long id) {
        return new ItemDto(itemRepository.
                findById(id)
                .orElseThrow(() -> new RuntimeException("no item found with id " + id)));
    }

    public ItemDto getItemByBarcode(String barcode) {

        try {
            return new ItemDto(itemRepository.findByBarcode(barcode));
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public List<ItemDto> getItemsByName(String name) {
        return itemRepository.findByNameContaining(name)
                .stream()
                .map(ItemDto::new)
                .toList();
    }

    public List<ItemDto> getItemsByBrand(String brand) {
        return itemRepository.
                findByBrandContaining(brand)
                .stream()
                .map(ItemDto::new)
                .toList();
    }

    public ItemDto addItem(ItemDto itemDto){
        Item item = new Item();
        item.setName(itemDto.getName());
        item.setBrand(itemDto.getBrand());
        item.setBarcode(itemDto.getBarcode());
        item.setCaloriesPer100g(itemDto.getCaloriesPer100g());
        item.setCarbsPer100g(itemDto.getCarbsPer100g());
        item.setFatPer100g(itemDto.getFatPer100g());
        item.setProteinPer100g(itemDto.getProteinPer100g());

        itemRepository.save(item);

        return new ItemDto(item);
    }

    public ItemDto updateItem(ItemDto itemDto) {
        Item item = itemRepository.findById(itemDto.getId()).orElseThrow(()-> new RuntimeException("no item found with id:" + itemDto.getId()));

        item.setName(itemDto.getName());
        item.setBrand(itemDto.getBrand());
        item.setBarcode(itemDto.getBarcode());
        item.setCaloriesPer100g(itemDto.getCaloriesPer100g());
        item.setCarbsPer100g(itemDto.getCarbsPer100g());
        item.setFatPer100g(itemDto.getFatPer100g());
        item.setProteinPer100g(itemDto.getProteinPer100g());

        itemRepository.save(item);

        return new ItemDto(item);
    }

}
