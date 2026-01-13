package com.cinemaProject.DTO.hall;

import jakarta.validation.constraints.*;

public record HallCreateDTO(
        @NotNull(message = "number of hall is null")
                @Min(value = 0, message = "value of hall number is under 0")
                @Max(value = 666, message = "value of hall is upper 666")
        Long hallNumber,
        @NotNull(message = "value of capacity is null")
                @Min(value = 1, message = "value of capacity is under 1")
                @Max(value = 222, message = "value of capacity is upper 222")
        Long capacity
) {
}
