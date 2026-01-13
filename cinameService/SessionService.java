package com.cinemaProject.cinameService;

import com.cinemaProject.DTO.hall.HallDTO;
import com.cinemaProject.DTO.session.*;

import java.time.LocalDateTime;
import java.util.*;


public interface SessionService {
    List<SessionDTO> findAll();

    SessionDTO findById(Long id);

    SessionDTO create(CreateSessionDTO session);

    SessionDTO update(Long id, UpdateSessionDTO session);

    void deleteSession(Long id);

    Map<HallDTO, List<LocalDateTime>> findByFilmAndTime(Long filmId);
}
