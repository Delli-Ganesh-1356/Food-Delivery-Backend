package com.food.foodsApi.Service;

import com.food.foodsApi.Entity.FoodEntity;
import com.food.foodsApi.Io.foodRequest;
import com.food.foodsApi.Io.foodResponse;
import com.food.foodsApi.Repository.foodRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service

public class FoodServiceImpl implements foodService{
   @Autowired
  private S3Client s3Client;
  @Autowired
  private foodRepository foodRepository;
  @Value("${aws.s3.bucketname}")
  private String bucketName;



    @Override
    public String uploadFile(MultipartFile file) {
     String fileNameExtension = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")+1);
       String key= UUID.randomUUID().toString()+"."+fileNameExtension;
       try {
           PutObjectRequest putObjectRequest = PutObjectRequest.builder().bucket(bucketName)
                   .key(key)
                   .acl("public-read")
                   .contentType(file.getContentType())
                   .build();
           PutObjectResponse putObjectResponse = s3Client.putObject(putObjectRequest, RequestBody.fromBytes(file.getBytes()));
           if (putObjectResponse.sdkHttpResponse().isSuccessful()) {
               return "https://"+bucketName+".s3.amazonaws.com/"+key;
           }
           else{
               throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"File upload failed");
           }
       }catch (IOException ex){
           throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"An error occured while loading the file");
       }
    }

    @Override
    public foodResponse addFood(foodRequest request, MultipartFile file) {
      FoodEntity newFoodEntity = convertEntity(request);
      String imageUrl =uploadFile(file);
      newFoodEntity.setImageUrl(imageUrl);
      newFoodEntity = foodRepository.save(newFoodEntity);
     return convertToResponse(newFoodEntity);
    }

    @Override
    public List<foodResponse> readFoods() {
        List<FoodEntity> databaseEntries = foodRepository.findAll();
        return databaseEntries.stream().map(object -> convertToResponse(object)).collect(Collectors.toList());
    }

    @Override
    public foodResponse readFood(String id) {
      FoodEntity existingFood = foodRepository.findById(id).orElseThrow(()-> new RuntimeException("Food not found for the ID: "+ id));
      return convertToResponse(existingFood);
    }

    @Override
    public boolean deleteFile(String filename) {
        DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
                .bucket(bucketName)
                .key(filename)
                .build();
        s3Client.deleteObject(deleteObjectRequest);
        return true;
    }

    @Override
    public void deleteFoodById(String id) {
        foodResponse response= readFood(id);
        String imageUrl= response.getImageUrl();
        String filename= imageUrl.substring(imageUrl.lastIndexOf("/")+1);
        boolean isFileDeleted=deleteFile(filename);
        if (isFileDeleted){
            foodRepository.deleteById(response.getId());
        }
    }

    private FoodEntity convertEntity(foodRequest request){
     return FoodEntity.builder()
              .name(request.getName())
              .description(request.getDescription())
              .category(request.getCategory())
              .price(request.getPrice())
              .build();
    }

    private foodResponse convertToResponse(FoodEntity entity){
     return  foodResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .category(entity.getCategory())
                .price(entity.getPrice())
                .imageUrl(entity.getImageUrl())
                .build();
    }
}
