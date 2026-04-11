package com.example.ratingsservice.repositories;

import com.example.ratingsservice.repositories.RatingRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import com.example.ratingsservice.models.RatingClass;
//the entity class and the primary key 's type 
public interface RatingRepository extends JpaRepository<RatingClass, Integer> {
//a method that's already implented by JpaRepo 
    List<RatingClass> findByUserId(String userId);
}