package com.example.movieBookingApplication.services;

import com.example.movieBookingApplication.DTO.BookingDto;
import com.example.movieBookingApplication.Entities.Booking;

import java.util.List;

public interface BookingService {
    Booking createBooking(BookingDto bookingDto);
    List<Booking> getShowBookings(Long showId);
    List<Booking>getUserBooking(Long userId);
    Booking confirmedBooking(Long bookingId);


}
