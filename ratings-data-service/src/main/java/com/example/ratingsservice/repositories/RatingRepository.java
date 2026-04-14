package com.example.ratingsservice.repositories;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.ratingsservice.models.RatingClass;

@Repository
public interface RatingRepository extends JpaRepository<RatingClass, Integer> {
    
    // Your existing method
    List<RatingClass> findByUserId(String userId);

    // 1. The Projection Interface for the custom query
    interface TrendingScore {
        String getMovieId();
        Double getAvgRating();
    }

    // 2. The Custom Query (Threshold Average)
    @Query("SELECT r.movieId AS movieId, AVG(r.rating) AS avgRating " +
           "FROM RatingClass r " +
           "GROUP BY r.movieId " +
           "HAVING COUNT(r.rating) > 3 " +
           "ORDER BY avgRating DESC")
    List<TrendingScore> findTopTrendingMovies(Pageable pageable);
}