package com.cinemaProject.cinemaController.realization;

import com.cinemaProject.DTO.author.*;
import com.cinemaProject.cinameService.AuthorService;
import com.cinemaProject.cinemaController.AuthorControllerAPI;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class AuthorControllerRealize implements AuthorControllerAPI {
    private final AuthorService authorService;

    public AuthorControllerRealize(AuthorService authorService) {
        this.authorService = authorService;
    }

    @Override
    public List<AuthorDTO> getAllAuthors() {
        return authorService.findAll();
    }

    @Override
    public AuthorDTO findAuthorById(Long id) {
        return authorService.findById(id);
    }

    @Override
    public AuthorDTO createAuthor( AuthorCreateDTO author) {
        return authorService.create(author);
    }

    @Override
    public AuthorDTO updateAuthor(Long id, AuthorUpdateDTO authorDTO) {
        return authorService.update(id,authorDTO);
    }

    @Override
    public void deleteAuthor(Long id) {
        authorService.deleteAuthor(id);
    }

    @Override
    public void addFilm(Long authorId, Long filmId) {
        authorService.addFilm(authorId,filmId);
    }

}
