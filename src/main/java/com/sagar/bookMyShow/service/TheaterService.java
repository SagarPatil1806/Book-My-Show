package com.sagar.bookMyShow.service;


import com.sagar.bookMyShow.dto.TheaterDto;
import com.sagar.bookMyShow.exception.ResourceNotFoundException;
import com.sagar.bookMyShow.modal.Theater;
import com.sagar.bookMyShow.repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TheaterService {
    @Autowired
    private TheaterRepository theaterRepository;


    public TheaterDto createTheater(TheaterDto theaterDto) {
        Theater theater = mapToEntity(theaterDto);

        Theater savedTheater = theaterRepository.save(theater);

        return mapToDto(savedTheater);
    }

    public TheaterDto getTheaterById(Long id) {
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TheaterNot Found with id" + id));

        return mapToDto(theater);
    }

    public List<TheaterDto> getAllTheaters()
    {
        List<Theater> theaters=theaterRepository.findAll();
         return theaters.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());

    }

    public List<TheaterDto> getAllTheatersByCity(String city)
    {
        List<Theater> theaters=theaterRepository.findByCity(city);
        return theaters.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());

    }

    //UpdateTheater

    //DeleteTheater



    private TheaterDto mapToDto(Theater theater)
    {
        TheaterDto theaterDto=new TheaterDto();
        theaterDto.setId(theater.getId());
        theaterDto.setName(theater.getName());
        theaterDto.setAddress(theater.getAddress());
        theaterDto.setCity(theater.getCity());
        theaterDto.setTotalScreens(theater.getTotalScreens());

        return theaterDto;
    }

    private Theater mapToEntity(TheaterDto theaterDto)
    {
        Theater theater=new Theater();
        theater.setName(theaterDto.getName());
        theater.setAddress(theaterDto.getAddress());
        theater.setCity(theaterDto.getCity());
        theater.setTotalScreens(theaterDto.getTotalScreens());

        return theater;
    }
}
