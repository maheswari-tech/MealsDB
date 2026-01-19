package com.mealplanr.mealdb.repository;

import com.mealplanr.mealdb.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
