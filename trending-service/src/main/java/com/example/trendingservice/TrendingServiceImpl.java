package com.example.trendingservice;

// Import the generated gRPC classes
import java.util.Arrays;

import com.example.trending.Empty;
import com.example.trending.Movie;
import com.example.trending.MovieList;
import com.example.trending.TrendingServiceGrpc;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class TrendingServiceImpl extends TrendingServiceGrpc.TrendingServiceImplBase {

    @Override
    public void getTopMovies(Empty request, StreamObserver<MovieList> responseObserver) {
        
        // Note: Protobuf int32 requires whole numbers, not decimals (4.8 -> 5)
        Movie movie1 = Movie.newBuilder()
                .setMovieId("1")
                .setRating(5)
                .build();

        Movie movie2 = Movie.newBuilder()
                .setMovieId("2")
                .setRating(4)
                .build();

        // Note: The method name must match your proto field "movielist"
        MovieList response = MovieList.newBuilder()
                .addAllMovielist(Arrays.asList(movie1, movie2))
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}