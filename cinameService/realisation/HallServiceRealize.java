package com.cinemaProject.cinameService.realisation;

import com.cinemaProject.DTO.hall.*;
import com.cinemaProject.cinemaRepo.HallRepo;
import com.cinemaProject.cinameService.HallService;
import com.cinemaProject.cinemaEntity.HallEntity;
import com.cinemaProject.exception.NotFoundException;
import com.cinemaProject.mapper.HallMaper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HallServiceRealize implements HallService {
    private final HallRepo hallRepo;
    private final HallMaper hallMaper;

    public HallServiceRealize(HallRepo hallRepo,  HallMaper hallMaper) {
        this.hallRepo = hallRepo;
        this.hallMaper = hallMaper;
    }

    @Override
    public List<HallDTO> findAll() {
        return hallMaper.toDTOList(hallRepo.findAll());
    }

    @Override
    public HallDTO findById(Long id) {
        HallEntity hallEntity = hallRepo.findById(id).
                orElseThrow(()->new NotFoundException("hall not found"));
        return hallMaper.toDTO(hallEntity);
    }

    @Override
    public HallDTO create(HallCreateDTO hall) {
        HallEntity hallEntity = hallMaper.DTOtoEntity(hall);

        return hallMaper.toDTO(hallRepo.save(hallEntity));
    }

    @Override
    public HallDTO update(Long id, HallUpdateDTO hall) {
        HallEntity hallEntity = hallRepo.findById(id).orElseThrow(
                ()->new NotFoundException("hall not found"));
        hallMaper.updateEntity(hallEntity,hall);
        return hallMaper.toDTO(hallRepo.save(hallEntity));
    }

    @Override
    public HallDTO changeCapacity(Long id, Long capacity) {
        HallEntity hall = hallRepo.findById(id).orElseThrow(()->new NotFoundException("hall not found"));
        hall.setCapacity(capacity);
        return hallMaper.toDTO(hallRepo.save(hall));
    }

    @Override
    public void deleteHall(Long id) {
            if (hallRepo.existsById(id)) {
                hallRepo.deleteById(id);
            } else throw new NotFoundException("hall not found");
    }
}
