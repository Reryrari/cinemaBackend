package com.cinemaProject.cinemaController;

import com.cinemaProject.DTO.author.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name="authors", description = "authors controller API")
@RequestMapping("api/authors")
public interface AuthorControllerAPI {
    @Operation(summary = "Get all authors")
    @GetMapping
    List<AuthorDTO> getAllAuthors();

    @Operation(summary = "Get author by id")
    @GetMapping("/{id}")
    AuthorDTO findAuthorById(@PathVariable("id")
                             @Positive(message = "author id must be positive")
                             Long id);

    @Operation(summary = "Create author")
    @PostMapping
    AuthorDTO createAuthor(@Valid @RequestBody AuthorCreateDTO author);

    @Operation(summary = "Update author")
    @PutMapping("/{id}")
    AuthorDTO updateAuthor(@PathVariable("id")
                           @Positive(message = "author id must be positive")
                           Long id,
                           @Valid @RequestBody AuthorUpdateDTO authorDTO);

    @Operation(summary = "Delete author by id")
    @DeleteMapping("/{id}")
    void deleteAuthor(@PathVariable("id")
                      @Positive(message = "author id must be positive")
                      Long id);

    @Operation(summary = "Add film to author by author id")
    @PostMapping("/{authorId}/films/{filmId}")
    void addFilm(@PathVariable("authorId")
                 @Positive(message = "author id must be positive")
                 Long authorId,
                 @PathVariable("filmId")
                 @Positive(message = "film id must be positive")
                 Long filmId);

}
