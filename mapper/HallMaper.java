package com.cinemaProject.mapper;

import com.cinemaProject.DTO.hall.*;
import com.cinemaProject.cinemaEntity.HallEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface HallMaper {

    HallDTO toDTO(HallEntity hallDTO);

    List<HallDTO> toDTOList(List<HallEntity> hallDTOList);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sessions", ignore = true)
    HallEntity DTOtoEntity(HallCreateDTO hallCreateDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sessions", ignore = true)
    void updateEntity(@MappingTarget HallEntity hallDTO, HallUpdateDTO hallUpdateDTO);
}
