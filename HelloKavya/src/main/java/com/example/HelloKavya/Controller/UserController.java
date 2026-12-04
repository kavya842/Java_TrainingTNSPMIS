package com.example.HelloKavya.Controller;

import com.example.HelloKavya.DTO.UserRequestDTO;
import com.example.HelloKavya.DTO.UserResponseDTO;
import com.example.HelloKavya.Service.UserService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Insert user
    @PostMapping
    public UserResponseDTO addUser(@RequestBody UserRequestDTO dto) {
        return userService.saveUser(dto);
    }

    // Get all users
    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }
}