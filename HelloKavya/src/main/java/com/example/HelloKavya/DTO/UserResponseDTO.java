package com.example.HelloKavya.DTO;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class UserResponseDTO {

    private Long amountId;
    private String name;
    private String email;
    private BigDecimal amount;
    private String address;
    private LocalDateTime createdAt;
}