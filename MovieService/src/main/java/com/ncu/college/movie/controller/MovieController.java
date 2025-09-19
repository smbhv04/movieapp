package com.ncu.college.movie.controller;

import com.ncu.college.movie.dto.MovieDto;
import com.ncu.college.movie.dto.BookingDto;
import com.ncu.college.movie.service.MovieService;
import com.ncu.college.movie.service.BookingServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/movies")
@RestController
public class MovieController {

    private final MovieService movieService;
    private final BookingServiceClient bookingServiceClient;

    @Autowired
    public MovieController(MovieService movieService, BookingServiceClient bookingServiceClient) {
        this.movieService = movieService;
        this.bookingServiceClient = bookingServiceClient;
    }

    @GetMapping("/all")
    public List<MovieDto> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/{movieId}")
    public MovieDto getMovieById(@PathVariable String movieId) {
        return movieService.getMovieById(movieId);
    }

    @PostMapping("/add")
    public String addMovie(@RequestBody MovieDto movieDto) {
        boolean success = movieService.addMovie(movieDto);
        return success ? "Movie added successfully" : "Failed to add movie";
    }

    // New endpoint to get movie's bookings via REST API
    @GetMapping("/{movieId}/bookings")
    public List<BookingDto> getMovieBookings(@PathVariable String movieId) {
        return bookingServiceClient.getBookingsByMovieId(movieId);
    }

    // New endpoint to get movie with its booking statistics
    @GetMapping("/{movieId}/stats")
    public MovieStatsResponse getMovieStats(@PathVariable String movieId) {
        MovieDto movie = movieService.getMovieById(movieId);
        List<BookingDto> bookings = bookingServiceClient.getBookingsByMovieId(movieId);
        
        int totalBookings = bookings != null ? bookings.size() : 0;
        int totalSeats = bookings != null ? bookings.stream().mapToInt(BookingDto::getSeats).sum() : 0;
        
        return new MovieStatsResponse(movie, totalBookings, totalSeats);
    }

    // Inner class for movie statistics response
    public static class MovieStatsResponse {
        public MovieDto movie;
        public int totalBookings;
        public int totalSeats;

        public MovieStatsResponse(MovieDto movie, int totalBookings, int totalSeats) {
            this.movie = movie;
            this.totalBookings = totalBookings;
            this.totalSeats = totalSeats;
        }

        // Getters
        public MovieDto getMovie() { return movie; }
        public int getTotalBookings() { return totalBookings; }
        public int getTotalSeats() { return totalSeats; }
    }
}
