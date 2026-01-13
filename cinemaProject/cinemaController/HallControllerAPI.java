package com.cinemaProject.cinemaController;

import com.cinemaProject.DTO.hall.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "halls", description = "Halls controller API")
@RequestMapping("api/halls")
public interface HallControllerAPI {
    @Operation(summary = "find all halls")
    @GetMapping
    List<HallDTO> findAll();

    @Operation(summary = "find hall by id")
    @GetMapping("/{id}")
    HallDTO findHallById(@PathVariable("id")
                         @Positive(message = "film id must be positive")
                         Long id);

    @Operation(summary = "Create new hall")
    @PostMapping
    HallDTO createHall(@Valid @RequestBody HallCreateDTO hall);

    @Operation(summary = "Change hall capacity by hall id")
    @PutMapping("/{id}/capacity")
    HallDTO changeCapacity(@PathVariable("id")
                           @Positive(message = "film id must be positive")
                           Long id,
                           @RequestBody Long capacity);

    @Operation(summary = "delete hall by id")
    @DeleteMapping("/{id}")
    void deleteHall(@PathVariable("id")
                    @Positive(message = "film id must be positive")
                    Long id);

    @Operation(summary = "Update hall")
    @PutMapping("/{id}")
    HallDTO updateHall(@PathVariable("id")
                       @Positive(message = "film id must be positive")
                       Long id,
                       @Valid  @RequestBody HallUpdateDTO hallDTO);

}
