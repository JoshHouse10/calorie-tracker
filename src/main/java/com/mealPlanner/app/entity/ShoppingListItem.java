package com.mealPlanner.app.entity;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class ShoppingListItem extends Entity{

    @ManyToOne(optional = false)
    @JoinColumn(name = "shopping_list_id", nullable = false)
    private ShoppingList shoppingList;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ingredient_id", nullable = false)
    private Item item;
    private Double grams;
}
