package com.example.service;


import com.example.entity.MealsSingleEntity;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.repositories.AllergensRepository;
import com.example.repositories.MealsRepository;
import com.example.repositories.MealsSingleEntityRepo;
import org.springframework.stereotype.Service;

@Service
public class MealsService {


    @Autowired
    MealsRepository mealsRepository;

    @Autowired
    AllergensRepository allergensRepository;

    @Autowired
    MealsSingleEntityRepo mealsSingleEntityRepo;

    public MealsSingleEntity addMeals(MealsSingleEntity meal) {
        return mealsSingleEntityRepo.save(meal);
    }

    public MealsSingleEntity getMeals(Long id) {
        return mealsSingleEntityRepo.findById(id).get();
    }
}
