package com.moviecatalogservice.resources; // Keep your existing package!

// 1. Add these new imports at the top
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moviecatalogservice.services.TrendingServiceClient;

@RestController
@RequestMapping("/catalog")
public class MovieCatalogResource {

    @Autowired
    private TrendingServiceClient trendingServiceClient;

    // ... your other existing services (movieInfoService, etc)

    // 2. REPLACE your old /trending method with this one:
    @GetMapping("/trending")
    public List<Map<String, Object>> getTrendingMovies() {
        // Fetch the complex Protobuf object from the other service
        com.example.trending.MovieList protoMovieList = trendingServiceClient.getTrending();
        
        // Map the gRPC "Movie" to a simple Java "Map" so Jackson can make JSON
        return protoMovieList.getMovielistList().stream().map(protoMovie -> {
            Map<String, Object> simpleMovie = new HashMap<>();
            simpleMovie.put("movieId", protoMovie.getMovieId());
            simpleMovie.put("rating", protoMovie.getRating());
            return simpleMovie;
        }).collect(Collectors.toList());
    }
}