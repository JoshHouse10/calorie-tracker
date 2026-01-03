package com.mealPlanner.app.entity;

import com.mealPlanner.app.enums.MealType;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@jakarta.persistence.Entity
public class Meal extends com.mealPlanner.app.entity.Entity {

private MealType mealType;
@ManyToOne(optional = false)
private Day day;
@OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
@JoinColumn(name = "macros_id", nullable = false)
private Macros macros;
@OneToMany(mappedBy = "meal", cascade = CascadeType.ALL, orphanRemoval = true)
private List<MealIngredient> mealIngredients = new ArrayList<>();


    public Meal() {
    }

    public Meal(MealType mealType, Day day, Macros macros, List<MealIngredient> mealIngredients) {
        this.mealType = mealType;
        this.day = day;
        this.macros = macros;
        this.mealIngredients = mealIngredients;
    }

    public MealType getMealType() {
        return mealType;
    }

    public void setMealType(MealType mealType) {
        this.mealType = mealType;
    }

    public Day getDay() {
        return day;
    }

    public void setDay(Day day) {
        this.day = day;
    }

    public Macros getMacros() {
        return macros;
    }

    public void setMacros(Macros macros) {
        this.macros = macros;
    }

    public List<MealIngredient> getMealIngredients() {
        return mealIngredients;
    }

    public void setMealIngredients(List<MealIngredient> mealIngredients) {
        this.mealIngredients = mealIngredients;
    }
}
