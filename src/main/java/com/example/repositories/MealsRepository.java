package com.example.repositories;

import com.example.entity.MealWithMultipleEntities;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MealsRepository extends JpaRepository<MealWithMultipleEntities, Long> {
}
