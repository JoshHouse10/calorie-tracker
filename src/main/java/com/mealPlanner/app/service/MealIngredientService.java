package com.mealPlanner.app.service;

import com.mealPlanner.app.dto.MealDto;
import com.mealPlanner.app.dto.MealIngredientDto;
import com.mealPlanner.app.entity.Macros;
import com.mealPlanner.app.entity.Meal;
import com.mealPlanner.app.entity.MealIngredient;
import com.mealPlanner.app.repository.MealIngredientRepository;
import com.mealPlanner.app.repository.MealRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MealIngredientService {

    private MealIngredientRepository mealIngredientRepository;
    private MealRepository mealRepository;

    public MealIngredientDto getMealIngredientById(Long id){
        return new MealIngredientDto(mealIngredientRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("no mealIngredient found with id:" + id)));
    }

    public List<MealIngredientDto> getMealIngredientsByMeal(MealDto mealDto){

        Meal meal = mealRepository.findById(mealDto.getId())
                .orElseThrow(() -> new RuntimeException("no meal found by id:" + mealDto.getId()));

        return mealIngredientRepository.findAllByMeal(meal).stream().map(MealIngredientDto::new).toList();

    }

    public MealIngredientDto addMealIngredient(MealIngredientDto mealIngredientDto){
        MealIngredient mealIngredient = new MealIngredient();
        mealIngredient.setMeal(mealIngredientDto.getMeal());
        mealIngredient.setItem(mealIngredientDto.getItem());
        mealIngredient.setGrams(mealIngredient.getGrams());
        mealIngredient.setMacros(calculateMealIngredientMacros(mealIngredient));

        mealIngredientRepository.save(mealIngredient);

        return new MealIngredientDto(mealIngredient);

    }

    public void deleteMealIngredient(MealIngredientDto mealIngredientDto){

        try {
            mealIngredientRepository.deleteById(mealIngredientDto.getId());
        } catch (RuntimeException e) {
            throw new RuntimeException("no mealIngredient found by id:" + mealIngredientDto.getId());
        }
    }

    public Macros calculateMealIngredientMacros(MealIngredient mealIngredient)
    {
        Macros macros = new Macros();

        int caloriesPerGram = mealIngredient.getItem().getCaloriesPer100g() / 100;
        int totalCalories = caloriesPerGram * mealIngredient.getGrams().intValue();
        macros.setCalories(totalCalories);

        double proteinPerGram = mealIngredient.getItem().getProteinPer100g() / 100;
        double totalProtein = proteinPerGram * mealIngredient.getGrams();
        macros.setProtein(totalProtein);

        double carbsPerGram = mealIngredient.getItem().getCarbsPer100g() / 100;
        double totalCarbs = carbsPerGram * mealIngredient.getGrams();
        macros.setCarbs(totalCarbs);

        double fatsPerGram = mealIngredient.getItem().getFatPer100g() / 100;
        double totalFats = fatsPerGram * mealIngredient.getGrams();

        macros.setFat(totalFats);


        return macros;
    }

}
