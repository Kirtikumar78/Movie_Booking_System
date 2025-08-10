package com.example.movieBookingApplication.services;

import com.example.movieBookingApplication.DTO.MovieDto;

import java.util.List;

public interface MovieService {
    List<MovieDto>getAllMovies();
    MovieDto addMovie(MovieDto movieDto);
    void deleteMovie(Long id);
    MovieDto updateMovie(Long id,MovieDto movieDto);
    List<MovieDto> getMovieByGenre(String genre);
    List<MovieDto>getMovieByLanguage(String language);
    MovieDto getMovieByName(String title);



}
