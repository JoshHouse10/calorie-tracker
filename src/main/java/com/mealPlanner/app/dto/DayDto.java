package com.mealPlanner.app.dto;

import com.mealPlanner.app.entity.Day;
import com.mealPlanner.app.entity.Meal;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data

public class DayDto extends EntityDto{

    private LocalDate date;
    List<Meal> meals = new ArrayList<>();

    public DayDto() {
    }

    public DayDto(Day day) {

        this.id = day.getId();
        this.date = day.getDate();
        this.meals = day.getMeals();
    }

    public LocalDate getDate() {
        return date;
    }

    public List<Meal> getMeals() {
        return meals;
    }
}
