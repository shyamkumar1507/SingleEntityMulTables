package com.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "meal")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SecondaryTable(name = "allergens", pkJoinColumns = @PrimaryKeyJoinColumn(name = "meal_id"))
public class MealsSingleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @Column(name = "price")
    private double price;
    @Column(name = "peanuts", table = "allergens")
    private boolean peanuts;
    @Column(name = "celery", table = "allergens")
    private boolean celery;
    @Column(name = "seseme_seeds", table = "allergens")
    private boolean sesameSeeds;

}
