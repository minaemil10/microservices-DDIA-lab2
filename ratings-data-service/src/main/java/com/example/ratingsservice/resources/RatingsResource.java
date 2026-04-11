package com.example.ratingsservice.resources;

import com.example.ratingsservice.models.Rating;
import com.example.ratingsservice.models.RatingClass;
import com.example.ratingsservice.models.UserRating;
import com.example.ratingsservice.repositories.RatingRepository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
@RestController
//GET /ratings/user1 
//appends the ratings part 
@RequestMapping("/ratings")
public class RatingsResource {
// injects it automatically to the repo
@Autowired private RatingRepository ratingRepository;
//then appends the user_id 
    @RequestMapping("/{userId}")
    public UserRating getRatingsOfUser(@PathVariable String userId) { 
        //we get data from database as int,userid, movieid and rating but the user don't need all of that so we map it to a list of movieId and rating 
        List<RatingClass> entities = ratingRepository.findByUserId(userId);
        List<Rating> ratings = new ArrayList<>();
        for (RatingClass e : entities) {
            ratings.add(new Rating(e.getMovieId(), e.getRating()));}
    
            return new UserRating(ratings);
    }
}