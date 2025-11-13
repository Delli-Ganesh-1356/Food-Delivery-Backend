package com.food.foodsApi.Controller;

import com.food.foodsApi.Io.UserRequest;
import com.food.foodsApi.Io.UserResponse;
import com.food.foodsApi.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController {

   private final UserService userService;


    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)

    public UserResponse register(@RequestBody UserRequest request) {
       return userService.registerUser(request);
    }
}
