package com.example.trendingservice;

public class RatingResponse {
    
    // These variable names MUST match the JSON keys coming from your Ratings service
    private String movieId;
    private Double avgRating;

    public RatingResponse() {}

    public String getMovieId() { return movieId; }
    public void setMovieId(String movieId) { this.movieId = movieId; }
    
    public Double getAvgRating() { return avgRating; }
    public void setAvgRating(Double avgRating) { this.avgRating = avgRating; }
}