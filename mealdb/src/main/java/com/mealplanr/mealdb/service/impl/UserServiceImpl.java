package com.mealplanr.mealdb.service.impl;

import com.mealplanr.mealdb.dto.UserDTO;
import com.mealplanr.mealdb.entity.User;
import com.mealplanr.mealdb.repository.UserRepository;
import com.mealplanr.mealdb.security.JwtUtil;
import com.mealplanr.mealdb.service.UserService;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger logger =
            LogManager.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void signup(UserDTO userDTO) {

        logger.info("Signup request for email: {}", userDTO.email);

        User user = new User();
        user.setUsername(userDTO.username);
        user.setEmail(userDTO.email);
        user.setPassword(passwordEncoder.encode(userDTO.password));
        user.setRole("USER");

        userRepository.save(user);
    }

    @Override
    public String login(UserDTO userDTO) {

        logger.info("Login request for email: {}", userDTO.email);

        User user = userRepository.findByEmail(userDTO.email)
                .orElseThrow(() -> new RuntimeException("Invalid email"));

        if (!passwordEncoder.matches(userDTO.password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return JwtUtil.generateToken(user.getEmail());
    }
}
