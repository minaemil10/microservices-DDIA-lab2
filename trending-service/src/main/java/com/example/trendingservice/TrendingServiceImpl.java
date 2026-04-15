package com.example.trendingservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;

import com.example.trending.Empty;
import com.example.trending.Movie;
import com.example.trending.MovieList;
import com.example.trending.TrendingServiceGrpc;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class TrendingServiceImpl extends TrendingServiceGrpc.TrendingServiceImplBase {

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public void getTopMovies(Empty request, StreamObserver<MovieList> responseObserver) {
        
        // 1. Fetch the aggregated JSON from the Ratings Service
        // IMPORTANT: Ensure this port matches your actual ratings-data-service port!
        String ratingsUrl = "http://localhost:8083/ratings/trending";
        RatingResponse[] topRatings = restTemplate.getForObject(ratingsUrl, RatingResponse[].class);

        // 2. Prepare the gRPC Protobuf List
        MovieList.Builder listBuilder = MovieList.newBuilder();

        // 3. Loop through the JSON data and build the Protobuf objects
        if (topRatings != null) {
            for (RatingResponse ratingData : topRatings) {
                Movie protoMovie = Movie.newBuilder()
                        .setMovieId(ratingData.getMovieId())
                        // Note: Our DB average is a Double (e.g., 4.5), but your trending.proto 
                        // expects an int32. We cast it to int here (4.5 becomes 4).
                        .setRating(ratingData.getAvgRating())
                        .build();
                
                listBuilder.addMovielist(protoMovie);
            }
        }

        // 4. Send the dynamic binary data back to the Catalog Service
        responseObserver.onNext(listBuilder.build());
        responseObserver.onCompleted();
    }
}