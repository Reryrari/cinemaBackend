package com.cinemaProject.cinameService.realisation;

import com.cinemaProject.cinemaRepo.AuthorRepo;
import com.cinemaProject.DTO.author.*;
import com.cinemaProject.cinemaRepo.FilmRepo;
import com.cinemaProject.cinameService.AuthorService;
import com.cinemaProject.cinemaEntity.AuthorEntity;
import com.cinemaProject.cinemaEntity.FilmEntity;
import com.cinemaProject.exception.NotFoundException;
import com.cinemaProject.mapper.AuthorMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceRealize implements AuthorService {
    private final AuthorRepo authorRepo;
    private final FilmRepo filmRepo;
    private final AuthorMapper authorMapper;

    public AuthorServiceRealize(AuthorRepo authorRepo, FilmRepo filmRepo, AuthorMapper authorMapper) {
        this.authorRepo = authorRepo;
        this.filmRepo = filmRepo;
        this.authorMapper = authorMapper;
    }

    @Override
    public List<AuthorDTO> findAll() {
        return authorMapper.toDTOList(authorRepo.findAll());
    }

    @Override
    public AuthorDTO findById(Long id) {
        AuthorEntity author = authorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id " + id));
        return authorMapper.toDTO(author);
    }


    @Override
    public AuthorDTO create(AuthorCreateDTO author) {
//        AuthorEntity authorEntity = authorMapper.DTOtoEntity(author);
//        return authorMapper.toDTO(authorRepo.save(authorEntity));

        AuthorEntity authorEntity = new AuthorEntity();
        authorEntity.setName(author.name());
        // НЕ присваиваем id
        AuthorEntity saved = authorRepo.save(authorEntity);
        return authorMapper.toDTO(saved);
    }

    @Override
    public AuthorDTO update(Long id, AuthorUpdateDTO author) {
        AuthorEntity authorEntity = authorRepo.findById(id).orElseThrow(
                ()->new NotFoundException("author not found")
        );

        authorMapper.updateEntity(authorEntity,author);
        return authorMapper.toDTO(authorRepo.save(authorEntity));
    }

    @Override
    public void deleteAuthor(Long id) {
        if (authorRepo.existsById(id)) authorRepo.deleteById(id);
        else throw new NotFoundException("author not found");
    }

    @Override
    public void addFilm(Long authorId, Long filmId) {
        FilmEntity film = filmRepo.findById(filmId).orElseThrow(() -> new NotFoundException("film not found"));

        AuthorEntity author = authorRepo.findById(authorId).orElseThrow(() -> new NotFoundException("author not found" ));

        author.getFilms().add(film);
        film.setAuthor(author);
        authorRepo.save(author);
    }
}
