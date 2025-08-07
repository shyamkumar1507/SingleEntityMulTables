package com.example.repositories;

import com.example.entity.MealsSingleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MealsSingleEntityRepo extends JpaRepository<MealsSingleEntity, Long> {
}
