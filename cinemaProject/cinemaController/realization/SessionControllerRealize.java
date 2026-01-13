package com.cinemaProject.cinemaController.realization;

import com.cinemaProject.DTO.hall.HallDTO;
import com.cinemaProject.DTO.session.*;
import com.cinemaProject.cinameService.SessionService;
import com.cinemaProject.cinemaController.SessionControllerAPI;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
@RestController
public class SessionControllerRealize implements SessionControllerAPI {
    private final SessionService sessionService;

    public SessionControllerRealize(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @Override
    public List<SessionDTO> findAll() {
        return sessionService.findAll();
    }

    @Override
    public SessionDTO findSessionById(Long id) {
        return sessionService.findById(id);
    }

    @Override
    public SessionDTO createSession(CreateSessionDTO session) {
        return sessionService.create(session);
    }

    @Override
    public SessionDTO updateSession(Long id, UpdateSessionDTO sessionDTO) {
        return sessionService.update(id,sessionDTO);
    }

    @Override
    public void deleteSession(Long id) {
        sessionService.deleteSession(id);
    }

    @Override
    public Map<HallDTO, List<LocalDateTime>> findByFilmAndTime(Long filmId) {
        return sessionService.findByFilmAndTime(filmId);
    }

}
