package com.example.movieBookingApplication.Repositories;

import com.example.movieBookingApplication.DTO.TheaterDto;
import com.example.movieBookingApplication.Entities.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TheaterRepo extends JpaRepository<Theater,Long> {
    List<Theater>findByTheaterLocation(String location);
}
