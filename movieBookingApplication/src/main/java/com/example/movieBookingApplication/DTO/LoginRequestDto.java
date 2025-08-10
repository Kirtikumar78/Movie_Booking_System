package com.example.movieBookingApplication.DTO;

import lombok.Builder;
import lombok.Data;

@Data
public class LoginRequestDto {
    private String username;
    private String password;
}
