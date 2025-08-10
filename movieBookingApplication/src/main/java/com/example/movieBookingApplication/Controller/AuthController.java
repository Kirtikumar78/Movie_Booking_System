package com.example.movieBookingApplication.Controller;

import com.example.movieBookingApplication.DTO.LoginRequestDto;
import com.example.movieBookingApplication.DTO.LoginResponseDto;
import com.example.movieBookingApplication.DTO.RegisterRequestDto;
import com.example.movieBookingApplication.Entities.User;
import com.example.movieBookingApplication.services.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthenticationService authenticationService;
    @PostMapping("/registernormaluser")
    public ResponseEntity<User>registerNormalUser(@RequestBody RegisterRequestDto registerRequestDto){
        return ResponseEntity.ok(authenticationService.registerNormalUser(registerRequestDto));
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto>login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authenticationService.login(loginRequestDto));
    }
}
