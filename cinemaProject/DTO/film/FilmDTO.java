package com.cinemaProject.DTO.film;

public record FilmDTO(
        Long id,
        String title,
        String genre,
        Long year,
        Long authorId
) {}
