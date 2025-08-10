package com.example.movieBookingApplication.Controller;

import com.example.movieBookingApplication.DTO.TheaterDto;
import com.example.movieBookingApplication.Repositories.TheaterRepo;
import com.example.movieBookingApplication.services.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
public class TheaterController {
    @Autowired
    private TheaterService theaterService;
    @Autowired
    private TheaterRepo theaterRepo;
    @PostMapping("/addTheater")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TheaterDto>addTheater(@RequestBody TheaterDto theaterDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(theaterService.addTheater(theaterDto));
    }
    @GetMapping("/getTheaterByLocation")
    public ResponseEntity<List<TheaterDto>>getTheaterByLocation(@RequestParam String location){
        return ResponseEntity.ok(theaterService.getTheaterByLocation(location));
    }
    @PutMapping("/updateTheater/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TheaterDto>updateTheater(@PathVariable Long id,@RequestBody TheaterDto theaterDto){

        return ResponseEntity.ok(theaterService.updateTheater(id,theaterDto));
    }
    @DeleteMapping("/deleteTheater/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void>deleteTheater(@PathVariable Long id){
        theaterService.deleteTheater(id);
        return ResponseEntity.ok().build();
    }

}
