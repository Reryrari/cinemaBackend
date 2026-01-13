package com.cinemaProject.cinemaController.realization;

import com.cinemaProject.DTO.film.*;
import com.cinemaProject.cinameService.FilmService;
import com.cinemaProject.cinemaController.FilmControllerAPI;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class FilmControllerRealize implements FilmControllerAPI {
    private final FilmService filmService;

    public FilmControllerRealize(FilmService filmService) {
        this.filmService = filmService;
    }

    @Override
    public List<FilmDTO> getAllFilms() {
        return filmService.findAll();
    }

    @Override
    public FilmDTO getFilmById(Long filmId) {
        return filmService.findById(filmId);
    }

    @Override
    public FilmDTO createFilm( FilmCreateDTO film) {
        return filmService.create(film);
    }

    @Override
    public FilmDTO updateFilm(Long id,  FilmUpdateDTO filmDTO) {
        return filmService.update(id, filmDTO);
    }

    @Override
    public void deleteFilm(Long id) {
        filmService.deleteFilm(id);

    }

}
