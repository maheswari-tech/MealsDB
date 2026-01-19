package com.mealplanr.mealdb.service;

import com.mealplanr.mealdb.dto.PaymentDTO;

public interface PaymentService {
    void makePayment(PaymentDTO paymentDTO);
}
