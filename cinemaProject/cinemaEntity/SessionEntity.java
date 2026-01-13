package com.cinemaProject.cinemaEntity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sessions")
@Getter
@Setter
@ToString
public class SessionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sessions_seq")
    @SequenceGenerator(name = "sessions_seq", sequenceName = "sessions_seq", allocationSize = 1)

    private Long id;
    private Long cost;
    private LocalDateTime time;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "hall_id")
    @JsonIgnore
    private HallEntity hall;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "film_id")
    @JsonIgnore
    private FilmEntity film;

    public SessionEntity() {
    }

    public SessionEntity(Long cost, HallEntity hall, FilmEntity film) {
        this.cost = cost;
        this.hall = hall;
        this.film = film;
    }
}
