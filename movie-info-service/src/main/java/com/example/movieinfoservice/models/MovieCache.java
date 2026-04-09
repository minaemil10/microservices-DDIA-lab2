package com.example.movieinfoservice.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "movies")
public class MovieCache {

    @Id
    private String movieId;
    private String name;
    private String description;
    private String cachedAt;

    public MovieCache() {
    }

    public MovieCache(String movieId, String name, String description, String cachedAt) {
        this.movieId = movieId;
        this.name = name;
        this.description = description;
        this.cachedAt = cachedAt;
    }

    public String getMovieId() {
        return movieId;
    }

    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCachedAt() {
        return cachedAt;
    }

    public void setCachedAt(String cachedAt) {
        this.cachedAt = cachedAt;
    }
}