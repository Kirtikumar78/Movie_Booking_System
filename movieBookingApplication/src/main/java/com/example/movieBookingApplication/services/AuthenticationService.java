package com.example.movieBookingApplication.services;

import com.example.movieBookingApplication.DTO.LoginRequestDto;
import com.example.movieBookingApplication.DTO.LoginResponseDto;
import com.example.movieBookingApplication.DTO.RegisterRequestDto;
import com.example.movieBookingApplication.Entities.User;
import com.example.movieBookingApplication.Repositories.UserRepository;
import com.example.movieBookingApplication.jwt.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthenticationService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtService jwtService;

    public User registerNormalUser(RegisterRequestDto registerRequestDto) {
        if (userRepository.findByUsername(registerRequestDto.getUsername()).isPresent()){
            throw new RuntimeException("User is already register");
        }
        Set<String>roles=new HashSet<>();
        roles.add("ROLE_USER");
        User user = new User();
        user.setUsername(registerRequestDto.getUsername());
        user.setEmail(registerRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
        user.setRoles(roles);
        return userRepository.save(user);
    }
    public User registerAdminUser(RegisterRequestDto registerRequestDto) {
        if (userRepository.findByUsername(registerRequestDto.getUsername()).isPresent()){
            throw new RuntimeException("User is already register");
        }
        Set<String>roles=new HashSet<>();
        roles.add("ROLE_ADMIN");
        roles.add("ROLE_USER");
        User user = new User();
        user.setUsername(registerRequestDto.getUsername());
        user.setEmail(registerRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
        user.setRoles(roles);
        return userRepository.save(user);
    }
    public LoginResponseDto login (LoginRequestDto loginRequestDto){
        User user = userRepository.findByUsername(loginRequestDto.getUsername()).orElseThrow(() -> new RuntimeException("user not found"));
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword())
        );
        String token= jwtService.generateToken(user);
        return LoginResponseDto.builder().jwtToken(token).username(user.getUsername()).roles(user.getRoles()).build();
    }
}
