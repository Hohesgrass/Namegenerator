package com.example.namegenerator.services;

import com.example.namegenerator.entities.Country;
import com.example.namegenerator.repositories.CountryRepository;

import java.util.List;

public class CountryService {

    private final CountryRepository countryRepository;

    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public List<Country> getAllCountries() {
        return countryRepository.findAll();
    }
}
