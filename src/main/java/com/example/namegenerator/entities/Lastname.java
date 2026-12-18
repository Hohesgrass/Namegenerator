package com.example.namegenerator.entities;

import jakarta.persistence.*;

@Entity
public class Lastname {

    @Id
    public int id;

    @Column(nullable = false, unique = true, length = 2)
    public String countryCode;

    @Column(nullable = false, unique = true)
    public String lastName;

    protected Lastname() { // To keep Hibernate happy
    }

}
