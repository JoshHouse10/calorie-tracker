package com.mealPlanner.app.repository;

import com.mealPlanner.app.entity.Day;
import com.mealPlanner.app.entity.Meal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MealRepository extends JpaRepository<Meal,Long> {

    public List<Meal> findAllByDay(Day day);
}
