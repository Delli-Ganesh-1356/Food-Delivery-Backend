package com.food.foodsApi.Repository;

import com.food.foodsApi.Entity.FoodEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface foodRepository extends MongoRepository<FoodEntity, String> {
}
