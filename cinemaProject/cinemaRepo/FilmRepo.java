package com.cinemaProject.cinemaRepo;

import com.cinemaProject.cinemaEntity.FilmEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmRepo extends JpaRepository<FilmEntity,Long> {
}
