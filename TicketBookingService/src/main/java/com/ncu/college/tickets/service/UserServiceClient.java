package com.ncu.college.tickets.service;

import com.ncu.college.tickets.dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class UserServiceClient {

    private final WebClient webClient;
    
    @Value("${user.service.url}")
    private String userServiceUrl;

    @Autowired
    public UserServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public UserDto getUserById(String userId) {
        try {
            return webClient.get()
                    .uri(userServiceUrl + "/users/" + userId)
                    .retrieve()
                    .bodyToMono(UserDto.class)
                    .block();
        } catch (Exception e) {
            System.err.println("Error calling user service: " + e.getMessage());
            return null;
        }
    }

    public boolean validateUser(String userId) {
        UserDto user = getUserById(userId);
        return user != null;
    }
}
