package com.cinemaProject.cinameService.realisation;

import com.cinemaProject.DTO.session.*;
import com.cinemaProject.cinameService.SessionService;
import com.cinemaProject.DTO.hall.HallDTO;
import com.cinemaProject.cinemaEntity.*;
import com.cinemaProject.cinemaRepo.*;
import com.cinemaProject.exception.NotFoundException;
import com.cinemaProject.mapper.HallMaper;
import com.cinemaProject.mapper.SessionMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SessionServiceRealize implements SessionService {
    private final SessionRepo sessionRepo;
    private final FilmRepo filmRepo;
    private final HallRepo hallRepo;
    private final SessionMapper sessionMapper;
    private final HallMaper hallMaper;

    public SessionServiceRealize(SessionRepo sessionRepo, FilmRepo filmRepo, HallRepo hallRepo, SessionMapper sessionMapper, HallMaper hallMaper) {
        this.sessionRepo = sessionRepo;
        this.filmRepo = filmRepo;
        this.hallRepo = hallRepo;
        this.sessionMapper = sessionMapper;
        this.hallMaper = hallMaper;
    }

    @Override
    public List<SessionDTO> findAll() {
        return sessionRepo.findAll().stream()
                .map(sessionMapper::toDTO)
                .toList();
    }

    @Override
    public SessionDTO findById(Long id) {
        SessionEntity sessionEntity = sessionRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("session not found"));
        return sessionMapper.toDTO(sessionEntity);
    }

    @Override
    public SessionDTO create(CreateSessionDTO session) {

        FilmEntity film = filmRepo.findById(session.filmId())
                .orElseThrow(() -> new NotFoundException("film not found"));

        HallEntity hall = hallRepo.findById(session.hallId())
                .orElseThrow(() -> new NotFoundException("hall not found"));

        SessionEntity sessionEntity = sessionMapper.DTOToEntity(session);
        sessionEntity.setFilm(film);
        sessionEntity.setHall(hall);

        return sessionMapper.toDTO(sessionRepo.save(sessionEntity));
    }

    @Override
    public SessionDTO update(Long id, UpdateSessionDTO session) {

        FilmEntity film = filmRepo.findById(session.filmId())
                .orElseThrow(() -> new NotFoundException("film not found"));

        HallEntity hall = hallRepo.findById(session.hallId())
                .orElseThrow(() -> new NotFoundException("hall not found"));

        SessionEntity sessionEntity = sessionRepo.findById(id).orElseThrow(
                () -> new NotFoundException("session not found"));
        sessionMapper.UpdateEntity(sessionEntity, session);
        sessionEntity.setFilm(film);
        sessionEntity.setHall(hall);
        return sessionMapper.toDTO(sessionRepo.save(sessionEntity));
    }

    @Override
    public void deleteSession(Long id) {
        if (sessionRepo.existsById(id)) {
            sessionRepo.deleteById(id);
        } else throw new NotFoundException("session not found");
    }

    @Override
    public Map<HallDTO, List<LocalDateTime>> findByFilmAndTime(Long filmId) {
        FilmEntity film = filmRepo.findById(filmId).
                orElseThrow(() -> new NotFoundException("film not found"));


        return sessionRepo.findAll()
                .stream()
                .filter(s -> s.getFilm().getId().equals(filmId))
                .collect(Collectors.groupingBy(
                        s -> hallMaper.toDTO(s.getHall()),
                        Collectors.mapping(SessionEntity::getTime,
                                Collectors.toList())
                ));
    }
}
