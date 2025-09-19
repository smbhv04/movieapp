package com.ncu.college.tickets.controller;

import com.ncu.college.tickets.dto.BookingDto;
import com.ncu.college.tickets.dto.UserDto;
import com.ncu.college.tickets.dto.MovieDto;
import com.ncu.college.tickets.service.BookingService;
import com.ncu.college.tickets.service.UserServiceClient;
import com.ncu.college.tickets.service.MovieServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/bookings")
@RestController
public class BookingController {

    private final BookingService bookingService;
    private final UserServiceClient userServiceClient;
    private final MovieServiceClient movieServiceClient;

    @Autowired
    public BookingController(BookingService bookingService, UserServiceClient userServiceClient, 
                           MovieServiceClient movieServiceClient) {
        this.bookingService = bookingService;
        this.userServiceClient = userServiceClient;
        this.movieServiceClient = movieServiceClient;
    }

    @GetMapping("/all")
    public List<BookingDto> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{bookingId}")
    public BookingDto getBookingById(@PathVariable String bookingId) {
        return bookingService.getBookingById(bookingId);
    }

    @GetMapping("/user/{userId}")
    public List<BookingDto> getBookingsByUser(@PathVariable String userId) {
        return bookingService.getBookingsByUserId(userId);
    }

    @GetMapping("/movie/{movieId}")
    public List<BookingDto> getBookingsByMovie(@PathVariable String movieId) {
        return bookingService.getBookingsByMovieId(movieId);
    }

    @PostMapping("/add")
    public String addBooking(@RequestBody BookingDto bookingDto) {
        boolean success = bookingService.addBooking(bookingDto);
        return success ? "Booking added successfully" : "Failed to add booking";
    }

    @PutMapping("/updateStatus/{bookingId}")
    public String updateBookingStatus(@PathVariable String bookingId, @RequestParam String status) {
        boolean success = bookingService.updateBookingStatus(bookingId, status);
        return success ? "Booking status updated successfully" : "Failed to update status";
    }

    @DeleteMapping("/delete/{bookingId}")
    public String deleteBooking(@PathVariable String bookingId) {
        boolean success = bookingService.deleteBooking(bookingId);
        return success ? "Booking deleted successfully" : "Failed to delete booking";
    }

    // New endpoint to get booking with user and movie details via REST API
    @GetMapping("/{bookingId}/details")
    public BookingDetailsResponse getBookingDetails(@PathVariable String bookingId) {
        BookingDto booking = bookingService.getBookingById(bookingId);
        if (booking == null) {
            return null;
        }

        UserDto user = userServiceClient.getUserById(booking.getUserId());
        MovieDto movie = movieServiceClient.getMovieById(booking.getMovieId());

        return new BookingDetailsResponse(booking, user, movie);
    }

    // New endpoint to validate booking data via REST API
    @PostMapping("/validate")
    public ValidationResponse validateBooking(@RequestBody BookingDto bookingDto) {
        boolean userValid = userServiceClient.validateUser(bookingDto.getUserId());
        boolean movieValid = movieServiceClient.validateMovie(bookingDto.getMovieId());

        return new ValidationResponse(userValid, movieValid, userValid && movieValid);
    }

    // Inner classes for responses
    public static class BookingDetailsResponse {
        public BookingDto booking;
        public UserDto user;
        public MovieDto movie;

        public BookingDetailsResponse(BookingDto booking, UserDto user, MovieDto movie) {
            this.booking = booking;
            this.user = user;
            this.movie = movie;
        }

        // Getters
        public BookingDto getBooking() { return booking; }
        public UserDto getUser() { return user; }
        public MovieDto getMovie() { return movie; }
    }

    public static class ValidationResponse {
        public boolean userValid;
        public boolean movieValid;
        public boolean overallValid;

        public ValidationResponse(boolean userValid, boolean movieValid, boolean overallValid) {
            this.userValid = userValid;
            this.movieValid = movieValid;
            this.overallValid = overallValid;
        }

        // Getters
        public boolean isUserValid() { return userValid; }
        public boolean isMovieValid() { return movieValid; }
        public boolean isOverallValid() { return overallValid; }
    }
}
