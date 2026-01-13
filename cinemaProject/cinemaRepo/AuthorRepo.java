package com.cinemaProject.cinemaRepo;

import com.cinemaProject.cinemaEntity.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AuthorRepo extends JpaRepository<AuthorEntity,Long> {
    List<AuthorEntity> findAll();

    Optional<AuthorEntity> findById(Long id);

}
