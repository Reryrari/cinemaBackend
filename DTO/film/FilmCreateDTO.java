package com.cinemaProject.DTO.film;

import jakarta.validation.constraints.*;

public record FilmCreateDTO(
        @NotBlank(message = "film name is empty")
        String title,
        @NotBlank(message = "genre name is empty")
        String genre,
        @NotNull(message = "year is null")
                @Min(value = 1866, message = "value of year is under 1866")
                @Max(value = 2026, message = "value of year is upper 2026")
        Long year,
        @NotNull(message = "author id is null")
        Long authorId
) {
}
