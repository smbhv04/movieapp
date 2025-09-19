package com.ncu.college.users.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.ncu.college.users.service.UserService;
import com.ncu.college.users.service.MovieServiceClient;
import com.ncu.college.users.service.BookingServiceClient;
import com.ncu.college.users.dto.UserDto;
import com.ncu.college.users.dto.MovieDto;
import com.ncu.college.users.dto.BookingDto;
import java.util.*;

@RequestMapping("/users")
@RestController
public class UserController {

    private final UserService userService;
    private final MovieServiceClient movieServiceClient;
    private final BookingServiceClient bookingServiceClient;

    @Autowired
    public UserController(UserService userService, MovieServiceClient movieServiceClient, 
                         BookingServiceClient bookingServiceClient) {
        this.userService = userService;
        this.movieServiceClient = movieServiceClient;
        this.bookingServiceClient = bookingServiceClient;
    }

    @GetMapping(path = "/allusers")
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable("id") String userId) {
        return userService.getUserById(userId);
    }

    @PostMapping("/add")
    public String addUser(@RequestBody UserDto userDto) {
        boolean success = userService.addUser(userDto);
        return success ? "User added successfully!" : "Failed to add user.";
    }

    // New endpoint to get user's bookings via REST API
    @GetMapping("/{userId}/bookings")
    public List<BookingDto> getUserBookings(@PathVariable String userId) {
        return bookingServiceClient.getBookingsByUserId(userId);
    }

    // New endpoint to get all movies via REST API
    @GetMapping("/movies")
    public List<MovieDto> getAllMovies() {
        return movieServiceClient.getAllMovies();
    }

    // New endpoint to get specific movie via REST API
    @GetMapping("/movies/{movieId}")
    public MovieDto getMovie(@PathVariable String movieId) {
        return movieServiceClient.getMovieById(movieId);
    }
}
