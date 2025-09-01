package com.example.userfetch.service;

import com.example.userfetch.dto.UserResponseDTO;
import com.example.userfetch.dto.api.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UserService {

    private static final String API_URL = "https://randomuser.me/api/";

    @Autowired
    private RestTemplate restTemplate;

    public UserResponseDTO fetchUser() {
        ApiResponse apiResponse = restTemplate.getForObject(API_URL, ApiResponse.class);

        ApiResponse.Result user = apiResponse.getResults().get(0);
        String fullName = user.getName().getFirst() + " " + user.getName().getLast();
        return new UserResponseDTO(fullName, user.getEmail(), user.getLocation().getCountry());
    }
}
