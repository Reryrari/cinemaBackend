package com.cinemaProject.cinemaEntity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "halls")
@Getter
@Setter
@ToString
public class HallEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "halls_seq")
    @SequenceGenerator(name = "halls_seq", sequenceName = "halls_seq", allocationSize = 1)
    private Long id;

    private Long hallNumber;
    private Long capacity;

    @JsonIgnore
    @OneToMany(mappedBy = "hall", cascade = CascadeType.ALL)
    private List<SessionEntity> sessions;

    public HallEntity() {
    }

    public HallEntity(Long hallNumber, Long capacity) {
        this.hallNumber = hallNumber;
        this.capacity = capacity;
    }

}
