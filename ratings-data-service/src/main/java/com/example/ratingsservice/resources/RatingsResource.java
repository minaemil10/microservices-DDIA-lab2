package com.example.ratingsservice.resources;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ratingsservice.models.Rating;
import com.example.ratingsservice.models.RatingClass;
import com.example.ratingsservice.models.UserRating;
import com.example.ratingsservice.repositories.RatingRepository;

@RestController
@RequestMapping("/ratings")
public class RatingsResource {

    @Autowired 
    private RatingRepository ratingRepository;

    // Your existing endpoint
    @RequestMapping("/{userId}")
    public UserRating getRatingsOfUser(@PathVariable String userId) { 
        List<RatingClass> entities = ratingRepository.findByUserId(userId);
        List<Rating> ratings = new ArrayList<>();
        for (RatingClass e : entities) {
            ratings.add(new Rating(e.getMovieId(), e.getRating()));
        }
        return new UserRating(ratings);
    }

    // --- NEW ENDPOINT FOR TRENDING ---
    @GetMapping("/trending")
    public List<RatingRepository.TrendingScore> getTrendingMovies() {
        // Asks the database to do the math and return only the top 10 results
        return ratingRepository.findTopTrendingMovies(PageRequest.of(0, 10));
    }
}