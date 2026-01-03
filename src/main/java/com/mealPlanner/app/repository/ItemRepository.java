package com.mealPlanner.app.repository;

import com.mealPlanner.app.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    public Item findByBarcode(String barcode);
    public List<Item> findByNameContaining(String name);
    public List<Item> findByBrandContaining(String brand);

}
