package com.ncu.college.tickets.service;

import com.ncu.college.tickets.dto.MovieDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class MovieServiceClient {

    private final WebClient webClient;
    
    @Value("${movie.service.url}")
    private String movieServiceUrl;

    @Autowired
    public MovieServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public MovieDto getMovieById(String movieId) {
        try {
            return webClient.get()
                    .uri(movieServiceUrl + "/movies/" + movieId)
                    .retrieve()
                    .bodyToMono(MovieDto.class)
                    .block();
        } catch (Exception e) {
            System.err.println("Error calling movie service: " + e.getMessage());
            return null;
        }
    }

    public boolean validateMovie(String movieId) {
        MovieDto movie = getMovieById(movieId);
        return movie != null;
    }
}
