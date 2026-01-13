package com.cinemaProject.cinameService;

import com.cinemaProject.DTO.film.*;

import java.util.List;


public interface FilmService {
    List<FilmDTO> findAll();

    FilmDTO findById(Long id);


    FilmDTO create(FilmCreateDTO film);

    FilmDTO update(Long id, FilmUpdateDTO film);

    void deleteFilm(Long id);

}
