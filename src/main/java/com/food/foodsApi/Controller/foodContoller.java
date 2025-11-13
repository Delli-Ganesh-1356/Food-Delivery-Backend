package com.food.foodsApi.Controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodsApi.Io.foodRequest;
import com.food.foodsApi.Io.foodResponse;
import com.food.foodsApi.Service.foodService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class foodContoller {

    private final foodService foodService;
    @PostMapping
    public foodResponse addFood(@RequestPart("food") String foodString,
                                @RequestPart("file")MultipartFile file){
        ObjectMapper objectMapper = new ObjectMapper();
        foodRequest request = null;
        try {
         request =   objectMapper.readValue(foodString, foodRequest.class);
        } catch (JsonProcessingException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid json format");
         }
     foodResponse response =   foodService.addFood(request, file);
        return response;
    }
    @GetMapping
    public List<foodResponse> readFoods() {
        return foodService.readFoods();
    }
    @GetMapping("/{id}")
    public foodResponse readFood(@PathVariable String id){
      return foodService.readFood(id);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFood(@PathVariable String id){
       foodService.deleteFoodById(id);
    }
}
