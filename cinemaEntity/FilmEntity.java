package com.cinemaProject.cinemaEntity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "films")

@Getter
@Setter
@ToString
public class FilmEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "films_seq")
    @SequenceGenerator(name = "films_seq", sequenceName = "films_seq", allocationSize = 1)
    private Long id;

    @Column(name = "title")
    private String title;

    @Column(name = "genre")
    private String genre;

    @Column(name = "year")
    private Long year;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id")
    private AuthorEntity author;

    @OneToMany(mappedBy = "film", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<SessionEntity> sessions;

    public FilmEntity() {
    }

    public FilmEntity(String title, String genre, Long year, AuthorEntity author) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.author = author;
    }
}
