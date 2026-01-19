package com.mealplanr.mealdb.repository;

import com.mealplanr.mealdb.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
