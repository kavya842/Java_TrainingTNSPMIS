package com.example.HelloKavya.DTO;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class UserRequestDTO {


    private String name;

    private String email;

    private BigDecimal amount;

    private String address;
}
