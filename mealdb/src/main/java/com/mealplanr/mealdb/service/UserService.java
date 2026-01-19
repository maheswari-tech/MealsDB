package com.mealplanr.mealdb.service;

import com.mealplanr.mealdb.dto.UserDTO;

public interface UserService {
    void signup(UserDTO userDTO);
    String login(UserDTO userDTO);
}
