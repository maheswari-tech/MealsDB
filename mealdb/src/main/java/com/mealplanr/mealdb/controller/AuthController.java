package com.mealplanr.mealdb.controller;

import com.mealplanr.mealdb.dto.UserDTO;
import com.mealplanr.mealdb.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody UserDTO userDTO) {
        userService.signup(userDTO);
        return ResponseEntity.ok("Signup successful");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserDTO userDTO) {
        String token = userService.login(userDTO);
        return ResponseEntity.ok(token);
    }
}


// package com.mealplanr.mealdb.controller;

// import com.mealplanr.mealdb.dto.UserDTO;
// import com.mealplanr.mealdb.service.UserService;

// import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/auth")
// @CrossOrigin
// public class AuthController {

//     private final UserService userService;

//     public AuthController(UserService userService) {
//         this.userService = userService;
//     }

//     @PostMapping("/signup")
//     public String signup(@RequestBody UserDTO userDTO) {
//         userService.signup(userDTO);
//         return "User registered successfully";
//     }

//     @PostMapping("/login")
//     public String login(@RequestBody UserDTO userDTO) {
//         return userService.login(userDTO);
//     }
// }
