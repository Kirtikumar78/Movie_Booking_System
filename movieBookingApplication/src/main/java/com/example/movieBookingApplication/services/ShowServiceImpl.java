package com.example.movieBookingApplication.services;

import com.example.movieBookingApplication.DTO.MovieDto;
import com.example.movieBookingApplication.DTO.ShowDto;
import com.example.movieBookingApplication.DTO.ShowResponseDto;
import com.example.movieBookingApplication.DTO.TheaterDto;
import com.example.movieBookingApplication.Entities.Booking;
import com.example.movieBookingApplication.Entities.Movie;
import com.example.movieBookingApplication.Entities.Show;
import com.example.movieBookingApplication.Entities.Theater;
import com.example.movieBookingApplication.Repositories.MovieRepository;
import com.example.movieBookingApplication.Repositories.ShowRepository;
import com.example.movieBookingApplication.Repositories.TheaterRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShowServiceImpl implements ShowService{
    @Autowired
    private ShowRepository showRepository;
    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private TheaterRepo theaterRepo;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ShowResponseDto createShow(ShowDto showDto) {
        Movie movie = movieRepository.findById(showDto.getMovieId()).orElseThrow(() -> new ResourceNotFoundException("Movie Not Found ! "+showDto.getMovieId()));
        Theater theater = theaterRepo.findById(showDto.getTheaterId()).orElseThrow(() -> new ResourceNotFoundException("No Theater Found "+showDto.getTheaterId()));
        //map DTO to Entity

        Show show = new Show();
        show.setShowTime(showDto.getShowTime());
        show.setPrice(showDto.getPrice());
        show.setMovie(movie);
        show.setTheater(theater);

        // 3) persist
        Show saved = showRepository.save(show);

        // 4) map to response DTO
        ShowResponseDto resp = new ShowResponseDto();
        resp.setShowTime(saved.getShowTime());
        resp.setPrice(saved.getPrice());
        // nested mapping
        resp.setMovie(modelMapper.map(saved.getMovie(), MovieDto.class));
        resp.setTheater(modelMapper.map(saved.getTheater(), TheaterDto.class));
        return resp;
    }

    @Override
    public void deleteShow(Long id) {
        
        Show show = showRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Show not Found with this id " + id));
        List<Booking> bookings = show.getBookings();
        if (!bookings.isEmpty()){
            throw new ResourceNotFoundException("Show can't delete Due to Existing Bookings");
        }
        else showRepository.delete(show);
    }

    @Override
    public List<Show> getAllShows() {
        return showRepository.findAll();
    }
    @Override
    public List<ShowDto>getShowsByMovie(Long movieId){
        List<Show> byMovieId = showRepository.findByMovieId(movieId);
        if(byMovieId.isEmpty()){
            throw new ResourceNotFoundException("Shows not found with this Movie id "+movieId);
        }
        return byMovieId.stream().map(show -> modelMapper.map(show,ShowDto.class)).collect(Collectors.toList());
    }
@Override
    public List<ShowDto>getShowsByTheater(Long theaterId){
    List<Show> byTheaterId = showRepository.findByTheaterId(theaterId);
    if (byTheaterId.isEmpty()){
        throw new ResourceNotFoundException("Shows not found with this Theater Id "+theaterId);
    }
    else return byTheaterId.stream().map(show -> modelMapper.map(show,ShowDto.class)).collect(Collectors.toList());
}

    @Override
    public ShowDto updateShow(ShowDto showDto, Long id) {
        Show existing = showRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Show not found with this id " + id));

        Movie movie = movieRepository.findById(showDto.getMovieId()).orElseThrow(() -> new ResourceNotFoundException("Movie Not Found ! "+showDto.getMovieId()));
        Theater theater = theaterRepo.findById(showDto.getTheaterId()).orElseThrow(() -> new ResourceNotFoundException("No Theater Found "+showDto.getTheaterId()));
        //map DTO to Entity
        modelMapper.map(showDto, existing);
        existing.setMovie(movie);
        existing.setTheater(theater);
        Show saved = showRepository.save(existing);
        //map Entity to DTO
        ShowDto resultDto = modelMapper.map(saved, ShowDto.class);
        resultDto.setMovieId(movie.getId());
        resultDto.setTheaterId(theater.getId());
        return resultDto;
    }


}
