package com.cinemaProject.DTO.session;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record CreateSessionDTO(
        @NotNull(message = "value of cost is null")
        @Positive(message = "value of cost is must be positive")
        Long cost,
        @NotNull(message = "time is null bro")
        @Future(message = "time must be future")
        LocalDateTime time,
        @NotNull(message = "hall id is null")
        @Positive(message = "value of hall id is must be positive")
        Long hallId,
        @NotNull(message = "film id is null")
        @Positive(message = "value of film id is must be positive")
        Long filmId
) {
}
