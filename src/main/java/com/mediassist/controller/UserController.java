
package com.mediassist.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mediassist.dto.UserRegistrationRequest;
import com.mediassist.dto.UserResponse;
import com.mediassist.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponse registerUser( @Valid @RequestBody UserRegistrationRequest request) {
         
        return userService.registerUser(request);
    }
}
