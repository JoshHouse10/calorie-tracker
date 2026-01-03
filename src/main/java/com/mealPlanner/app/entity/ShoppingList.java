package com.mealPlanner.app.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

public class ShoppingList extends Entity {

    @OneToMany(mappedBy = "shopping_list", cascade = CascadeType.ALL, orphanRemoval = true)
    private ShoppingListItem shoppingListItem;
    private Double total;
}
