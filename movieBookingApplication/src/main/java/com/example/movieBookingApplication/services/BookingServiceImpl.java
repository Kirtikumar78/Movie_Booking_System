package com.example.movieBookingApplication.services;

import com.example.movieBookingApplication.DTO.BookingDto;
import com.example.movieBookingApplication.Entities.Booking;
import com.example.movieBookingApplication.Entities.BookingStatus;
import com.example.movieBookingApplication.Entities.Show;
import com.example.movieBookingApplication.Entities.User;
import com.example.movieBookingApplication.Repositories.BookingRepo;
import com.example.movieBookingApplication.Repositories.ShowRepository;
import com.example.movieBookingApplication.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static java.lang.Long.sum;

@Service

public class BookingServiceImpl implements BookingService {
    @Autowired
    private BookingRepo bookingRepo;
    @Autowired
    private ShowRepository showRepository;
    @Autowired
    private UserRepository userRepository;
    @Override
    public Booking createBooking(BookingDto bookingDto) {
        Show show = showRepository.findById(bookingDto.getShowId()).orElseThrow(() -> new ResourceNotFoundException("Show Not Found "));
        if(!isSeatsAvailable(show.getId(),bookingDto.getNumberOfSeats())){
            throw new ResourceNotFoundException("Not enough seats are available");
        }
        validateDuplicateSeats(show.getId(),bookingDto.getSeatNumbers());
        User user=userRepository.findById(bookingDto.getUserId()).orElseThrow(()->new ResourceNotFoundException("User not found "));
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setNumberOfSeats(bookingDto.getNumberOfSeats());
        booking.setSeatNumbers(bookingDto.getSeatNumbers());
        booking.setPrice(CalculateTotalAmount(show.getPrice(),bookingDto.getNumberOfSeats()));
        booking.setBookingTime(LocalDateTime.now());
        booking.setBookingStatus(BookingStatus.PENDING);
        return bookingRepo.save(booking);



    }

    public boolean isSeatsAvailable (Long showid,Integer numberOfSeats){
        Show show = showRepository.findById(showid).orElseThrow(() -> new ResourceNotFoundException("Show Not Found "));
        int bookedSeats=show.getBookings().stream()
                            .filter(booking ->booking.getBookingStatus()!= BookingStatus.CANCELLED)
                .mapToInt(Booking::getNumberOfSeats)
                .sum();
        return (show.getTheater().getTheaterCapacity()-bookedSeats)>=numberOfSeats;
    }
    public void validateDuplicateSeats(Long showId, List<String>seatNumbers){
        Show show = showRepository.findById(showId).orElseThrow(() -> new ResourceNotFoundException("Show Not Found "));
        Set<String>occupiedSeats=show.getBookings().stream().filter(b->b.getBookingStatus()!=BookingStatus.CANCELLED)
                .flatMap(b->b.getSeatNumbers().stream())
                .collect(Collectors.toSet());
        List<String> duplicateSeats=seatNumbers.stream()
                .filter(occupiedSeats::contains).collect(Collectors.toList());
        if(!duplicateSeats.isEmpty()){
            throw new ResourceNotFoundException("Seats are already booked");
        }
    }
    public Double CalculateTotalAmount(Double price, Integer numberOfSeats){
        return price*numberOfSeats;
    }
    public List<Booking>getUserBooking(Long userId){
        return bookingRepo.findByUserId(userId);
    }

    @Override
    public Booking confirmedBooking(Long bookingId) {
        Booking booking = bookingRepo.findById(bookingId).orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        if (booking.getBookingStatus()!=BookingStatus.PENDING){
            throw new ResourceNotFoundException("Booking is not in Pending ");
        }
        //Payment process
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        return bookingRepo.save(booking);
    }
    public Booking CancelBooking (Long bookingId){
        Booking booking = bookingRepo.findById(bookingId).orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        validateCancellation(booking);
        booking.setBookingStatus(BookingStatus.CANCELLED);
        return bookingRepo.save(booking);
    }
    public void validateCancellation (Booking booking){
        LocalDateTime showTime=booking.getShow().getShowTime();
        LocalDateTime deadLineTime=showTime.minusHours(2);
        if (LocalDateTime.now().isAfter(deadLineTime)){
            throw new ResourceNotFoundException("Cannot cancel the booking ");


        }
        if (booking.getBookingStatus()==BookingStatus.CANCELLED){
            throw new RuntimeException("Booking Already Being Cancelled");
        }
    }

    public List<Booking>getShowBookings(Long showId){
        return bookingRepo.findByShowId(showId);
    }
}
