package com.example.trending;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.Arrays;

@GrpcService
public class TrendingServiceImpl extends TrendingServiceGrpc.TrendingServiceImplBase {

    @Override
    public void getTopMovies(Empty request, StreamObserver<MovieList> responseObserver) {

        Movie movie1 = Movie.newBuilder()
                .setMovieId("1")
                .setRating(4.8)
                .build();

        Movie movie2 = Movie.newBuilder()
                .setMovieId("2")
                .setRating(4.5)
                .build();

        MovieList response = MovieList.newBuilder()
                .addAllMovies(Arrays.asList(movie1, movie2))
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}