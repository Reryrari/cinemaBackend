package com.cinemaProject.mapper;

import com.cinemaProject.DTO.film.*;
import com.cinemaProject.cinemaEntity.FilmEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FilmMapper {
    @Mapping(source = "author.id", target = "authorId")
    FilmDTO toDTO(FilmEntity film);

    List<FilmDTO> toDTOList(List<FilmEntity> films);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "sessions", ignore = true)
    FilmEntity DTOToEntity(FilmCreateDTO filmCreateDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "sessions", ignore = true)
    void updateEntity(@MappingTarget FilmEntity film, FilmUpdateDTO filmUpdateDTO);
}
