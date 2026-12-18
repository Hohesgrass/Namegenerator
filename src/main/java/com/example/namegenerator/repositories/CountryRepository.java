package com.example.namegenerator.repositories;

import com.example.namegenerator.entities.Country;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

public interface CountryRepository extends Repository<Country, String> {
    Country save(Country country);

    Optional<Country> findById(String countryCode);

    List<Country> findAll();

}