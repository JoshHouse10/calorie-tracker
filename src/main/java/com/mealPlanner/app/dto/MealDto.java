package com.mealPlanner.app.dto;

import com.mealPlanner.app.entity.Day;
import com.mealPlanner.app.entity.Macros;
import com.mealPlanner.app.entity.Meal;
import com.mealPlanner.app.entity.MealIngredient;
import com.mealPlanner.app.enums.MealType;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class MealDto extends EntityDto {

    private MealType mealType;
    private Day day;
    private Macros macros;
    private List<MealIngredient> mealIngredients = new ArrayList<>();

    public MealDto() {
    }

    public MealDto(Meal meal) {
        this.id = meal.getId();
        this.day = meal.getDay();
        this.mealType = meal.getMealType();
        this.mealIngredients = meal.getMealIngredients();
    }

    public MealType getMealType() {
        return mealType;
    }

    public Day getDay() {
        return day;
    }

    public Macros getMacros() {
        return macros;
    }

    public List<MealIngredient> getMealIngredients() {
        return mealIngredients;
    }
}
