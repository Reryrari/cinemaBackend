package com.cinemaProject.DTO.author;

public record AuthorDTO(
        Long id,
        String name,
        int filmCount
) {}