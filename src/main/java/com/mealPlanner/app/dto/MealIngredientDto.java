package com.mealPlanner.app.dto;

import com.mealPlanner.app.entity.Item;
import com.mealPlanner.app.entity.Macros;
import com.mealPlanner.app.entity.Meal;
import com.mealPlanner.app.entity.MealIngredient;
import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
public class MealIngredientDto extends EntityDto {

    private Meal meal;
    private Item item;
    private Double grams;
    private Macros macros;

    public MealIngredientDto() {
    }

    public MealIngredientDto(MealIngredient mealIngredient) {

        this.id = mealIngredient.getId();
        this.meal = mealIngredient.getMeal();
        this.item = mealIngredient.getItem();
        this.grams = mealIngredient.getGrams();
        this.macros = mealIngredient.getMacros();
    }

    public Meal getMeal() {
        return meal;
    }

    public Item getItem() {
        return item;
    }

    public Double getGrams() {
        return grams;
    }

    public Macros getMacros() {
        return macros;
    }
}
