package com.cinemaProject.cinameService;

import com.cinemaProject.DTO.author.*;

import java.util.List;

public interface AuthorService {
    List<AuthorDTO> findAll();

    AuthorDTO findById(Long id);

    AuthorDTO create(AuthorCreateDTO author);

    AuthorDTO update(Long id, AuthorUpdateDTO author);

    void deleteAuthor(Long id);

    void addFilm(Long authorId, Long filmId);


}
