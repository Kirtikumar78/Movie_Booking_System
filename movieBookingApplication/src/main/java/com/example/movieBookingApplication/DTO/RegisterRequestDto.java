package com.example.movieBookingApplication.DTO;

import lombok.Builder;
import lombok.Data;

@Data
public class RegisterRequestDto {
    private String username;
    private String email;
    private String password;

}
