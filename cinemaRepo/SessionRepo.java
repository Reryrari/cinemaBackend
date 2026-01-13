package com.cinemaProject.cinemaRepo;

import com.cinemaProject.cinemaEntity.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepo extends JpaRepository<SessionEntity,Long> {
}
