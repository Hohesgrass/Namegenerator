package com.example.namegenerator.entities;

import com.example.namegenerator.enums.Gender;
import jakarta.persistence.*;


@Entity
public class Firstname {
    @Id
    @Column(nullable = false, unique = true)
    private int id;
    @Column(nullable = false, unique = true, length = 2)
    private String countryCode;
    @Column(nullable = false, length = 2)
    private int year;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;
    @Column(nullable = false)
    private String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    protected Firstname() { // To keep Hibernate happy
    }
}
