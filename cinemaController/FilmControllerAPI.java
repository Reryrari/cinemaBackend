package com.cinemaProject.cinemaController;

import com.cinemaProject.DTO.film.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Films", description = "Film controller API")
@RequestMapping("api/films")
public interface FilmControllerAPI {
    @Operation(summary = "Get all films")
    @GetMapping
    List<FilmDTO> getAllFilms();

    @Operation(summary = "Get film by id")
    @GetMapping("/{id}")
    FilmDTO getFilmById(@PathVariable("id")
                        @Positive(message = "film id must be positive")
                        Long filmId);

    @Operation(summary = "Create film from json body")
    @PostMapping
    FilmDTO createFilm(@Valid @RequestBody FilmCreateDTO film);

    @Operation(summary = "Delete film by id")
    @DeleteMapping("/{id}")
    void deleteFilm(@PathVariable("id")
                    @Positive(message = "film id must be positive")
                    Long id);

    @Operation(summary = "Update film")
    @PutMapping("/{id}")
    FilmDTO updateFilm(@PathVariable("id")
                       @Positive(message = "film id must be positive")
                       Long id,
                       @Valid @RequestBody FilmUpdateDTO filmDTO);
}
