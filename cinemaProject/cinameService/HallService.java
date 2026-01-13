package com.cinemaProject.cinameService;

import com.cinemaProject.DTO.hall.*;

import java.util.List;


public interface HallService {
    List<HallDTO> findAll();

    HallDTO findById(Long id);

    HallDTO create(HallCreateDTO hall);

    HallDTO update(Long id, HallUpdateDTO hall);

    HallDTO changeCapacity(Long id, Long capacity);

    void deleteHall(Long id);

}
