package com.example.movieBookingApplication.DTO;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ShowResponseDto {
    private LocalDateTime showTime;
    private Double price;
    private MovieDto movie;
    private TheaterDto theater;
    private List<BookingDto>bookings;

}
