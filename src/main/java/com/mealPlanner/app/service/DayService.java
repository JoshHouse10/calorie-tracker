package com.mealPlanner.app.service;

import com.mealPlanner.app.dto.DayDto;
import com.mealPlanner.app.entity.Day;
import com.mealPlanner.app.repository.DayRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DayService {

    private DayRepository dayRepository;

    public DayDto findDayById(Long id){

        Day day = dayRepository.findById(id).orElseThrow(() -> new RuntimeException("no day found with id:" + id));

        return new DayDto(day);

    }

    private DayDto addDay(DayDto dayDto){
        Day day = new Day();
        day.setDate(dayDto.getDate());
        day.setMeals(dayDto.getMeals());
        dayRepository.save(day);

        return new DayDto(day);
    }
}
