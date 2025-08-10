package com.example.movieBookingApplication.services;

import com.example.movieBookingApplication.DTO.ShowDto;
import com.example.movieBookingApplication.DTO.ShowResponseDto;
import com.example.movieBookingApplication.Entities.Show;

import java.util.List;

public interface ShowService {
    ShowResponseDto createShow(ShowDto showDto);
    void deleteShow(Long id);
    List<Show> getAllShows();
    List<ShowDto>getShowsByMovie(Long movieId);

    List<ShowDto>getShowsByTheater(Long theaterId);
    ShowDto updateShow(ShowDto showDto,Long id);

}
