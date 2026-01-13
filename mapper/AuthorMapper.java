package com.cinemaProject.mapper;

import com.cinemaProject.DTO.author.*;
import com.cinemaProject.cinemaEntity.AuthorEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    @Mapping(target = "filmCount", expression = "java(getFilmCount(author))")
    AuthorDTO toDTO(AuthorEntity author);

    default int getFilmCount(AuthorEntity author) {
        if (author == null || author.getFilms() == null) return 0;
        return author.getFilms().size();
    }

    List<AuthorDTO> toDTOList(List<AuthorEntity> authors);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "films", ignore = true)
    AuthorEntity DTOtoEntity(AuthorCreateDTO authorCreateDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "films", ignore = true)
    void updateEntity(@MappingTarget AuthorEntity authorDTO, AuthorUpdateDTO authorUpdateDTO);
}

