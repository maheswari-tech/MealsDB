package com.mealplanr.mealdb.repository;

import com.mealplanr.mealdb.entity.Meal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MealRepository extends JpaRepository<Meal, Long> {
}
