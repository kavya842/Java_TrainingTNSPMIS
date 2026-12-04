package com.example.HelloKavya.Service;

import com.example.HelloKavya.DTO.UserRequestDTO;
import com.example.HelloKavya.DTO.UserResponseDTO;
import com.example.HelloKavya.entity.User;
import com.example.HelloKavya.Repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Insert user
    public UserResponseDTO saveUser(UserRequestDTO dto) {

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setAmount(dto.getAmount());
        user.setAddress(dto.getAddress());

        User savedUser = userRepository.save(user);

        UserResponseDTO response = new UserResponseDTO();

        response.setAmountId(savedUser.getAmountId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());
        response.setAmount(savedUser.getAmount());
        response.setAddress(savedUser.getAddress());
        response.setCreatedAt(savedUser.getCreatedAt());

        return response;
    }

    // Get all users
    public List<UserResponseDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> {
                    UserResponseDTO response = new UserResponseDTO();

                    response.setAmountId(user.getAmountId());
                    response.setName(user.getName());
                    response.setEmail(user.getEmail());
                    response.setAmount(user.getAmount());
                    response.setAddress(user.getAddress());
                    response.setCreatedAt(user.getCreatedAt());

                    return response;
                })
                .toList();
    }
}