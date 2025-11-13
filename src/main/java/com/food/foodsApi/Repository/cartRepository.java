package com.food.foodsApi.Repository;

import com.food.foodsApi.Entity.CartEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface cartRepository extends MongoRepository<CartEntity, String> {
      Optional <CartEntity>findByUserId(String userId);

      void deleteByUserId(String userId);
}
