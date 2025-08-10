package com.example.movieBookingApplication.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class modelmappperConfig {
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
