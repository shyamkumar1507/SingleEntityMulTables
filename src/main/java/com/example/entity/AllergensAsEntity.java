package com.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "allergens")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AllergensAsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "meal_id")
    private Long mealId;

    @OneToOne
    @PrimaryKeyJoinColumn(name = "meal_id")
    private MealWithMultipleEntities meal;

    @Column(name = "peanuts")
    private boolean peanuts;

    @Column(name = "celery")
    private boolean celery;

    @Column(name = "seseme_seeds")
    private boolean sesameSeeds;
}
