package com.cinemaProject.cinemaRepo;

import com.cinemaProject.cinemaEntity.HallEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HallRepo extends JpaRepository<HallEntity,Long> {
}
