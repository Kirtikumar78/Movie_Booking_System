package com.example.movieBookingApplication.services;

import com.example.movieBookingApplication.DTO.MovieDto;
import com.example.movieBookingApplication.Entities.Movie;
import com.example.movieBookingApplication.Repositories.MovieRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MovieServiceImpl implements MovieService {
    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<MovieDto> getAllMovies() {
        movieRepository.findAll();
        return null;
    }

    @Override
    public MovieDto addMovie(MovieDto movieDto) {
        MovieDto movieDto1 = new MovieDto();
        movieDto1.setName(movieDto.getName());
        movieDto1.setDuration(movieDto.getDuration());
        movieDto1.setDescription(movieDto.getDescription());
        movieDto1.setLanguage(movieDto.getLanguage());
        movieDto1.setGenre(movieDto.getGenre());
        movieDto1.setReleaseDate(movieDto.getReleaseDate());
        Movie map = modelMapper.map(movieDto, Movie.class);
        Movie savedMovie = movieRepository.save(map);
        return modelMapper.map(savedMovie,MovieDto.class);
    }

    @Override
    public void deleteMovie(Long id) {
        Movie movie = movieRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Movie Not Found"));
        movieRepository.delete(movie);
    }

    @Override
    public MovieDto updateMovie(Long id, MovieDto movieDto) {
        Movie movie = movieRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Movie Not Found"));
        MovieDto movieDto1 = new MovieDto();
        movieDto1.setName(movieDto.getName());
        movieDto1.setDuration(movieDto.getDuration());
        movieDto1.setDescription(movieDto.getDescription());
        movieDto1.setLanguage(movieDto.getLanguage());
        movieDto1.setGenre(movieDto.getGenre());
        movieDto1.setReleaseDate(movieDto.getReleaseDate());
        Movie map = modelMapper.map(movieDto, Movie.class);
        Movie savedMovie = movieRepository.save(map);
        return modelMapper.map(savedMovie,MovieDto.class);

    }

    @Override
    public List<MovieDto> getMovieByGenre(String genre) {
        List<Movie> byGenre = movieRepository.findByGenre(genre);
        if(byGenre.isEmpty()){
            throw new ResourceNotFoundException("Movie not found with this genre "+genre);
        }
        else {
            return byGenre.stream().map(e->modelMapper.map(e,MovieDto.class)).collect(Collectors.toList());
        }
    }

    @Override
    public List<MovieDto> getMovieByLanguage(String language) {
        List<Movie> byLanguage = movieRepository.findByLanguage(language);
        if(byLanguage.isEmpty()){
            throw new ResourceNotFoundException("Movie not found with this language "+language);
        }
        else {
            return byLanguage.stream().map(e->modelMapper.map(e,MovieDto.class)).collect(Collectors.toList());
        }
    }    

    @Override
    public MovieDto getMovieByName(String title) {
        Movie byName = movieRepository.findByName(title);
        if (byName==null){
            throw new ResourceNotFoundException("Movie is not present of this title "+ title);

        }
        return modelMapper.map(byName,MovieDto.class);
    }




}
