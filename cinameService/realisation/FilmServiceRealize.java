package com.cinemaProject.cinameService.realisation;

import com.cinemaProject.cinemaRepo.AuthorRepo;
import com.cinemaProject.DTO.film.*;
import com.cinemaProject.cinemaRepo.FilmRepo;
import com.cinemaProject.cinameService.FilmService;
import com.cinemaProject.cinemaEntity.AuthorEntity;
import com.cinemaProject.cinemaEntity.FilmEntity;
import com.cinemaProject.exception.NotFoundException;
import com.cinemaProject.mapper.FilmMapper;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FilmServiceRealize implements FilmService {
    private final FilmRepo filmRepo;
    private final AuthorRepo authorRepo;
    private final FilmMapper filmMapper;

    public FilmServiceRealize(FilmRepo filmRepo, AuthorRepo authorRepo, FilmMapper filmMapper) {
        this.filmRepo = filmRepo;
        this.authorRepo = authorRepo;
        this.filmMapper = filmMapper;
    }

    @Override
    public List<FilmDTO> findAll() {
        return filmMapper.toDTOList(filmRepo.findAll());
    }

    @Override
    public FilmDTO findById(Long id) {
        FilmEntity filmEntity = filmRepo.findById(id)
                .orElseThrow(()->new NotFoundException("film not found"));
        return filmMapper.toDTO(filmEntity);
    }

    @Override
    public FilmDTO create(FilmCreateDTO film) {
        AuthorEntity authorEntity = authorRepo.findById(film.authorId()).orElseThrow(
                ()->new NotFoundException("author not found"));

        FilmEntity filmEntity = filmMapper.DTOToEntity(film);
        filmEntity.setAuthor(authorEntity);

        return filmMapper.toDTO(filmRepo.save(filmEntity));
    }

    @Override
    public FilmDTO update(Long id, FilmUpdateDTO film) {
        FilmEntity filmEntity = filmRepo.findById(id).orElseThrow(
                ()->new NotFoundException("film not found"));

        filmMapper.updateEntity(filmEntity,film);

        AuthorEntity author = authorRepo.findById(film.authorId()).orElseThrow(
                ()-> new NotFoundException("author not found"));

        filmEntity.setAuthor(author);
        return filmMapper.toDTO(filmRepo.save(filmEntity));
    }

    @Override
    public void deleteFilm(Long id) {
        if (filmRepo.existsById(id)) {
            filmRepo.deleteById(id);
        } else throw new NotFoundException("film not found");
    }
}
