package com.cinemaProject.DTO.session;

import java.time.LocalDateTime;

public record SessionDTO(
        Long id,
        Long filmId,
        String filmTitle,
        Long hallId,
        Long hallNumber,
        LocalDateTime time
) {}