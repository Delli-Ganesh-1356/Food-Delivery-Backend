package com.food.foodsApi.Service;

import com.food.foodsApi.Io.foodRequest;
import com.food.foodsApi.Io.foodResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface foodService {

   String uploadFile(MultipartFile file);
   foodResponse addFood(foodRequest request, MultipartFile file);

   List<foodResponse>readFoods();
   foodResponse readFood(String id);

  boolean deleteFile(String filename);

  void deleteFoodById(String id);
}

