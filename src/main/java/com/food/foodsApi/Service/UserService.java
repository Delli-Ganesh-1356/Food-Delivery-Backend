package com.food.foodsApi.Service;

import com.food.foodsApi.Io.UserRequest;
import com.food.foodsApi.Io.UserResponse;

public interface UserService {
   UserResponse registerUser(UserRequest request);

   String findByUserId();
}
