package com.example.namegenerator.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Country {
    @Id
    @Column(length=2, nullable=false)
    private String countryCode;

    @Column(nullable=false)
    private String countryName;

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    protected Country() { // To keep Hibernate happy
    }
}