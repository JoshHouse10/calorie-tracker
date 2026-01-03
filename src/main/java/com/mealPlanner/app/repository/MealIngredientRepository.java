package com.mealPlanner.app.repository;

import com.mealPlanner.app.entity.Meal;
import com.mealPlanner.app.entity.MealIngredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MealIngredientRepository extends JpaRepository<MealIngredient, Long> {

    public List<MealIngredient> findAllByMeal(Meal meal);

}
