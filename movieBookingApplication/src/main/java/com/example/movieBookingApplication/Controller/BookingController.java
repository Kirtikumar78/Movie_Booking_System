package com.example.movieBookingApplication.Controller;

import com.example.movieBookingApplication.DTO.BookingDto;
import com.example.movieBookingApplication.Entities.Booking;
import com.example.movieBookingApplication.Entities.BookingStatus;
import com.example.movieBookingApplication.services.BookingService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
    @Autowired
    private BookingService bookingService;
    @PostMapping("/createBookings")
    public ResponseEntity<Booking>creteBooking(@RequestBody BookingDto bookingDto){
        return ResponseEntity.ok(bookingService.createBooking(bookingDto));
    }
    @GetMapping("/getUserBookings/{id}")
    public ResponseEntity<List<Booking>>getUserBookings(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getUserBooking(id));
    }
    @GetMapping("/getShowBookings/{id}")
    public ResponseEntity<List<Booking>>getShowBookings(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getShowBookings(id));
    }
    @PutMapping("{id}/confirm")
    public ResponseEntity<Booking>confirmBooking(@PathVariable Long id){
        return  ResponseEntity.ok(bookingService.confirmedBooking(id));
}
    @PutMapping("{id}/cancel")
    public ResponseEntity<Booking>cancelBooking(@PathVariable Long id){
        return  ResponseEntity.ok(bookingService.confirmedBooking(id));
    }
//    @GetMapping("/getBookingsByStatus/{bookingStatus}")
//    public ResponseEntity<List<Booking>>getBookingsByStatus(@PathVariable BookingStatus bookingStatus){
//        return ResponseEntity.ok(bookingStatus.getBookingsByStatus(bookingStatus));
//    }
}
