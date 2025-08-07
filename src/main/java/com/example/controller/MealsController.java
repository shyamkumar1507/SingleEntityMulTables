package com.example.controller;

import com.example.entity.MealWithMultipleEntities;
import com.example.entity.MealsSingleEntity;
import com.example.service.MealsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class MealsController {

    @Autowired
    MealsService mealsService;

    @PostMapping("/register-meals")
    public ResponseEntity<MealsSingleEntity> addMeals(@RequestBody MealsSingleEntity meal) {
        MealsSingleEntity savedMeal = mealsService.addMeals(meal);
        return ResponseEntity.ok().body(savedMeal);
    }

   @GetMapping("/get-meals")
    public ResponseEntity<MealsSingleEntity> getMeals(@RequestParam("id") Long id) {
        MealsSingleEntity meal = mealsService.getMeals(id);
        if (meal == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(meal);
    }

}
