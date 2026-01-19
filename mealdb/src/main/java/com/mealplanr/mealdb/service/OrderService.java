package com.mealplanr.mealdb.service;

import com.mealplanr.mealdb.dto.OrderDTO;

public interface OrderService {
    void placeOrder(OrderDTO orderDTO);
}
