package com.ncu.college.movie.service;

import com.ncu.college.movie.dto.BookingDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class BookingServiceClient {

    private final WebClient webClient;
    
    @Value("${booking.service.url}")
    private String bookingServiceUrl;

    @Autowired
    public BookingServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public List<BookingDto> getBookingsByMovieId(String movieId) {
        try {
            return webClient.get()
                    .uri(bookingServiceUrl + "/bookings/movie/" + movieId)
                    .retrieve()
                    .bodyToFlux(BookingDto.class)
                    .collectList()
                    .block();
        } catch (Exception e) {
            System.err.println("Error calling booking service: " + e.getMessage());
            return null;
        }
    }
}
