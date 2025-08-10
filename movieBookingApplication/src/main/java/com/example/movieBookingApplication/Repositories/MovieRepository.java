package com.example.movieBookingApplication.Repositories;

import com.example.movieBookingApplication.DTO.MovieDto;
import com.example.movieBookingApplication.Entities.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie,Long> {
    List<Movie> findByGenre(String genre);
    List<Movie> findByLanguage(String language);
    Movie findByName(String title);

}
