package com.example.movieBookingApplication.Controller;

import com.example.movieBookingApplication.DTO.ShowDto;
import com.example.movieBookingApplication.DTO.ShowResponseDto;
import com.example.movieBookingApplication.Entities.Show;
import com.example.movieBookingApplication.services.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {
    @Autowired
    private ShowService showService;
    @PostMapping("/createShow")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ShowResponseDto>createShow(@RequestBody ShowDto showDto){
        return ResponseEntity.ok(showService.createShow(showDto));
    }
    @GetMapping("/getAllShows")
    public ResponseEntity<List<Show>>getAllShows(){
        return ResponseEntity.ok(showService.getAllShows());
    }
    @GetMapping("/getShowsByMovie/{id}")
    public ResponseEntity<List<ShowDto>>getShowsByMovie(@PathVariable Long id){
        return ResponseEntity.ok(showService.getShowsByMovie(id));
    }

    @GetMapping("/getShowsByTheater/{id}")
    public ResponseEntity<List<ShowDto>>getShowsByTheater(@PathVariable Long id){
        return ResponseEntity.ok(showService.getShowsByTheater(id));
    }

    @PutMapping("/updateShow/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ShowDto>updateShow(@RequestBody ShowDto showDto,@PathVariable Long id){
        return ResponseEntity.ok(showService.updateShow(showDto,id));

    }
    @DeleteMapping("/deleteShow/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void>deleteShow(@PathVariable Long id){
        showService.deleteShow(id);
        return ResponseEntity.ok().build();
    }


}
