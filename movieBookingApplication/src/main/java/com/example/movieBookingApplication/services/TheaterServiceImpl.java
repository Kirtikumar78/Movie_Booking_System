package com.example.movieBookingApplication.services;

import com.example.movieBookingApplication.DTO.TheaterDto;
import com.example.movieBookingApplication.Entities.Theater;
import com.example.movieBookingApplication.Repositories.TheaterRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TheaterServiceImpl implements TheaterService{
    @Autowired
    private TheaterRepo theaterRepo;
    @Autowired
    private ModelMapper  modelMapper;
    @Override
    public TheaterDto addTheater(TheaterDto theaterDto) {
        TheaterDto theaterDto1 = new TheaterDto();
        theaterDto1.setTheaterLocation(theaterDto.getTheaterLocation());
        theaterDto1.setTheaterCapacity(theaterDto.getTheaterCapacity());
        theaterDto1.setTheaterName(theaterDto.getTheaterName());
        theaterDto1.setTheaterScreenType(theaterDto.getTheaterScreenType());
        Theater map = modelMapper.map(theaterDto1, Theater.class);
        Theater save = theaterRepo.save(map);

        return modelMapper.map(save,TheaterDto.class);
    }

    @Override
    public TheaterDto updateTheater(Long id, TheaterDto theaterDto) {
        TheaterDto theaterDto1 = new TheaterDto();
        theaterDto1.setTheaterLocation(theaterDto.getTheaterLocation());
        theaterDto1.setTheaterCapacity(theaterDto.getTheaterCapacity());
        theaterDto1.setTheaterName(theaterDto.getTheaterName());
        theaterDto1.setTheaterScreenType(theaterDto.getTheaterScreenType());
        Theater map = modelMapper.map(theaterDto1, Theater.class);
        Theater save = theaterRepo.save(map);

        return modelMapper.map(save,TheaterDto.class);
    }

    @Override
    public void deleteTheater(Long id) {
        Theater theater = theaterRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Theater not found with this id" + id));
        theaterRepo.delete(theater);
    }

    @Override
    public List<TheaterDto> getTheaterByLocation(String location) {
        List<Theater> entities = theaterRepo.findByTheaterLocation(location);
        if (entities.isEmpty()){
            throw new ResourceNotFoundException("Theater not found with given location "+location);
        }

        return entities.stream().map(e->modelMapper.map(e,TheaterDto.class)).collect(Collectors.toList());
    }


}
