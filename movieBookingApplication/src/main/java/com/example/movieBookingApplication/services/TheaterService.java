package com.example.movieBookingApplication.services;

import com.example.movieBookingApplication.DTO.TheaterDto;

import java.util.List;

public interface TheaterService {
    TheaterDto addTheater(TheaterDto theaterDto);
    TheaterDto updateTheater(Long id,TheaterDto theaterDto);
    void deleteTheater(Long id);
    List<TheaterDto>getTheaterByLocation(String location);

}
