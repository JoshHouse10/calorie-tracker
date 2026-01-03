package com.mealPlanner.app.service;

import com.mealPlanner.app.dto.DayDto;
import com.mealPlanner.app.dto.MealDto;
import com.mealPlanner.app.entity.Day;
import com.mealPlanner.app.entity.Macros;
import com.mealPlanner.app.entity.Meal;
import com.mealPlanner.app.entity.MealIngredient;
import com.mealPlanner.app.repository.DayRepository;
import com.mealPlanner.app.repository.MealRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MealService {

    private MealRepository mealRepository;
    private DayRepository dayRepository;


    public MealDto getMealById(Long id){

        Meal meal = mealRepository.findById(id).orElseThrow(() -> new RuntimeException("no meal found with id:" + id));
        return new MealDto(meal);
    }

    public List<MealDto> getMealsByDay(DayDto dayDto){
        Day day = dayRepository.findById(dayDto.getId())
                .orElseThrow(() -> new RuntimeException("no day found with id:" + dayDto.getId()));

        List<MealDto> mealsByDay = mealRepository.findAllByDay(day)
                .stream()
                .map(MealDto::new)
                .toList();

        return mealsByDay;
    }

    public MealDto updateMeal(MealDto mealDto) {
        Meal meal = mealRepository.findById(mealDto.getId()).orElseThrow(() -> new RuntimeException("no meal found with id:" + mealDto.getId()));
        meal.setDay(mealDto.getDay());
        meal.setMealIngredients(mealDto.getMealIngredients());
        meal.setMacros(calculateMealMacros(meal));

        mealRepository.save(meal);

        return new MealDto(meal);
    }

    public MealDto addMeal(MealDto mealDto){
        Meal meal = new Meal();
        meal.setMealType(mealDto.getMealType());
        meal.setMealIngredients(mealDto.getMealIngredients());
        meal.setDay(mealDto.getDay());
        meal.setMacros(calculateMealMacros(meal));

        return new MealDto(meal);
    }

    public void deleteMeal(MealDto mealDto){
        Meal meal = mealRepository.findById(mealDto.getId()).orElseThrow(() -> new RuntimeException("no meal found with id:" + mealDto.getId()));
        mealRepository.delete(meal);
    }

    public Macros calculateMealMacros(Meal meal){

        Macros macros = new Macros();

        int totalCalories = 0;
        double totalProtein = 0;
        double totalCarbs = 0;
        double totalFats = 0;

        for(MealIngredient mealIngredient: meal.getMealIngredients()) {

            totalCalories += mealIngredient.getMacros().getCalories();
            totalProtein += mealIngredient.getMacros().getProtein();
            totalCarbs += mealIngredient.getMacros().getCarbs();
            totalFats += mealIngredient.getMacros().getFat();

        }

        macros.setCalories(totalCalories);
        macros.setProtein(totalProtein);
        macros.setFat(totalFats);
        macros.setCarbs(totalCarbs);

        return macros;

    }


}
