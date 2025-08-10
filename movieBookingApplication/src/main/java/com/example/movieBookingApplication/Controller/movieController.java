package com.example.movieBookingApplication.Controller;

import com.example.movieBookingApplication.DTO.MovieDto;
import com.example.movieBookingApplication.services.MovieServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class movieController {
    @Autowired
    private MovieServiceImpl movieService;
    @GetMapping("/getAllMovies")

    public ResponseEntity<List<MovieDto>>getAllMovies(@RequestBody MovieDto movieDto){
        List<MovieDto> allMovies = movieService.getAllMovies();
        return ResponseEntity.ok(allMovies);

    }
    @PostMapping("/addMovie")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MovieDto>addMovie(@RequestBody MovieDto movieDto){
        return ResponseEntity.ok(movieService.addMovie(movieDto));

    }
    @GetMapping("/getMoviesByGenre")
    public ResponseEntity<List<MovieDto>>getMoviesByGenre(@RequestParam String genre){
        List<MovieDto> movieByGenre = movieService.getMovieByGenre(genre);
        return ResponseEntity.ok(movieByGenre);

    }
    @GetMapping("/getMoviesByLanguage")
    public ResponseEntity<List<MovieDto>>getMoviesByLanguage(@RequestParam String language){
        List<MovieDto> allMovies = movieService.getMovieByLanguage(language);
        return ResponseEntity.ok(allMovies);
    }
    @GetMapping("/getMoviesByTitle")
    public ResponseEntity<MovieDto>getMoviesTitle(@RequestParam String title){
        MovieDto movieByName = movieService.getMovieByName(title);
        return ResponseEntity.ok(movieByName);

    }
    @PutMapping("/updateMovie/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MovieDto>updateMovie(@PathVariable Long id,@RequestBody MovieDto movieDto){
        MovieDto movieDto1 = movieService.updateMovie(id, movieDto);
        return ResponseEntity.status(HttpStatus.OK).body(movieDto1);

    }
    @DeleteMapping("/deleteMovie/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void>deleteMovie(@PathVariable Long id){
        movieService.deleteMovie(id);
        return  ResponseEntity.status(HttpStatus.OK).build();
    }
}
