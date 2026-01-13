package com.cinemaProject.DTO.author;

import jakarta.validation.constraints.NotBlank;

public record AuthorUpdateDTO(
        @NotBlank(message = "имя автора не может быть пустым")
        String name
) {
}
