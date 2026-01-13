package com.cinemaProject.cinemaController;

import com.cinemaProject.DTO.hall.HallDTO;
import com.cinemaProject.DTO.session.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
@Tag(name = "sessions", description = "sessions controller API")
@RequestMapping("/api/sessions")
public interface SessionControllerAPI {
    @Operation(summary = "Get all film sessions")
    @GetMapping
    List<SessionDTO> findAll();

    @Operation(summary = "Find session by id")
    @GetMapping("/{id}")
    SessionDTO findSessionById(@PathVariable("id")
                               @Positive(message = "session id must be positive")
                               Long id);

    @Operation(summary = "Crete session")
    @PostMapping
    SessionDTO createSession(@Valid @RequestBody CreateSessionDTO session);

    @Operation(summary = "Delete session by id")
    @DeleteMapping("/{id}")
    void deleteSession(@PathVariable("id")
                       @Positive(message = "session id must be positive")
                       Long id);

    @Operation(summary = "find all sessions with film by id AYE edition")
    @GetMapping("/by-film/{filmId}")
    Map<HallDTO, List<LocalDateTime>> findByFilmAndTime(@PathVariable("filmId")
                                                        @Positive(message = "session id must be positive")
                                                        Long filmId);

    @Operation(summary = "Update session")
    @PutMapping("/{id}")
    SessionDTO updateSession (@PathVariable("id")
                              @Positive(message = "session id must be positive")
                              Long id,
                              @Valid
                              @RequestBody UpdateSessionDTO sessionDTO);
}
