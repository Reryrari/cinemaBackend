package com.cinemaProject.mapper;

import com.cinemaProject.DTO.session.*;
import com.cinemaProject.cinemaEntity.SessionEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SessionMapper {

    @Mapping(source = "film.id", target = "filmId")
    @Mapping(source = "film.title", target = "filmTitle")
    @Mapping(source = "hall.id", target = "hallId")
    @Mapping(source = "hall.hallNumber", target = "hallNumber")
    SessionDTO toDTO(SessionEntity session);

    List<SessionDTO> toDTOList(List<SessionEntity> sessions);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hall", ignore = true)
    @Mapping(target = "film", ignore = true)
    SessionEntity DTOToEntity(CreateSessionDTO sessionDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hall", ignore = true)
    @Mapping(target = "film", ignore = true)
    void UpdateEntity(@MappingTarget SessionEntity sessionEntity, UpdateSessionDTO sessionDTO);


}
