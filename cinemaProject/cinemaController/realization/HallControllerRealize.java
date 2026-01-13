package com.cinemaProject.cinemaController.realization;

import com.cinemaProject.DTO.hall.*;
import com.cinemaProject.cinameService.HallService;
import com.cinemaProject.cinemaController.HallControllerAPI;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class HallControllerRealize implements HallControllerAPI {
    private final HallService hallService;

    public HallControllerRealize(HallService hallService) {
        this.hallService = hallService;
    }

    @Override
    public List<HallDTO> findAll() {
        return hallService.findAll();
    }

    @Override
    public HallDTO findHallById(Long id) {
        return hallService.findById(id);
    }

    @Override
    public HallDTO createHall( HallCreateDTO hall) {
        return hallService.create(hall);
    }

    @Override
    public HallDTO updateHall(Long id, HallUpdateDTO hallDTO) {
        return hallService.update(id,hallDTO);
    }

    @Override
    public HallDTO changeCapacity(Long id, Long capacity) {
        return hallService.changeCapacity(id,capacity);
    }

    @Override
    public void deleteHall(Long id) {
        hallService.deleteHall(id);
    }

}
