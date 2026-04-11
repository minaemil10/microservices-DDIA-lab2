package com.example.trending;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.Arrays;
//registers this as a grpc service 
@GrpcService
//it indicates it's implementing the service defined in protobuffer 
public class TrendingServiceImpl extends TrendingServiceGrpc.TrendingServiceImplBase {

    @Override
    //receives empty from client and senda a list 
    //streamObserver is a way to send response back (channel)
    public void getTopMovies(Empty request, StreamObserver<MovieList> responseObserver) {
    //new builder -> creates an object step by step 
    //.build -> creates the final object 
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
    //sends response to client 
        responseObserver.onNext(response);
    //close connection 
        responseObserver.onCompleted();
    }
}