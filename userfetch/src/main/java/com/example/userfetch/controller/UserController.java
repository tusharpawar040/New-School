package com.example.userfetch.controller;

import com.example.userfetch.dto.UserResponseDTO;
import com.example.userfetch.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fetch-user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public UserResponseDTO getUser() {
        return userService.fetchUser();
    }
}
