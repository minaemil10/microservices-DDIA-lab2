package com.moviecatalogservice.services;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

// The corrected generated Protobuf classes
import com.example.trending.TrendingServiceGrpc;
import com.example.trending.Empty;
import com.example.trending.MovieList;

@Service
public class TrendingServiceClient {

    // The name "trending-service" MUST match the name in application.properties
    @GrpcClient("trending-service")
    private TrendingServiceGrpc.TrendingServiceBlockingStub trendingStub;

    public MovieList getTrending() {
        // 1. Build the empty request using the 'Empty' class
        Empty request = Empty.newBuilder().build();
        
        // 2. Make the remote gRPC call over HTTP/2
        return trendingStub.getTopMovies(request);
    }
}