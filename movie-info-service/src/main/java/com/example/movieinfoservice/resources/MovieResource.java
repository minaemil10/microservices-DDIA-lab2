package com.example.movieinfoservice.resources;

import com.example.movieinfoservice.models.Movie;
import com.example.movieinfoservice.models.MovieCache;
import com.example.movieinfoservice.models.MovieSummary;
import com.example.movieinfoservice.repository.MovieCacheRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/movies")
public class MovieResource {

    @Value("${api.key}")
    private String apiKey;

    private final RestTemplate restTemplate;
    private final MovieCacheRepository movieCacheRepository;

    public MovieResource(RestTemplate restTemplate, MovieCacheRepository movieCacheRepository) {
        this.restTemplate = restTemplate;
        this.movieCacheRepository = movieCacheRepository;
    }

    @RequestMapping("/{movieId}")
    public Movie getMovieInfo(@PathVariable("movieId") String movieId) {

        Optional<MovieCache> cachedMovie = movieCacheRepository.findById(movieId);

        if (cachedMovie.isPresent()) {
            MovieCache movie = cachedMovie.get();
            System.out.println("Cache HIT for movieId = " + movieId);
            return new Movie(movie.getMovieId(), movie.getName(), movie.getDescription());
        }

        System.out.println("Cache MISS for movieId = " + movieId);

        final String url = "https://api.themoviedb.org/3/movie/" + movieId + "?api_key=" + apiKey;
        MovieSummary movieSummary = restTemplate.getForObject(url, MovieSummary.class);

        MovieCache movieCache = new MovieCache(
                movieId,
                movieSummary.getTitle(),
                movieSummary.getOverview(),
                LocalDateTime.now().toString()
        );

        movieCacheRepository.save(movieCache);

        return new Movie(movieId, movieSummary.getTitle(), movieSummary.getOverview());
    }
}