package com.mealPlanner.app.entity;

import jakarta.persistence.*;

@MappedSuperclass

public class Entity {

    @Id
    @SequenceGenerator(name = "sequence_generator", allocationSize = 1)
    @GeneratedValue(generator = "sequence_generator",  strategy = GenerationType.SEQUENCE)
    Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
