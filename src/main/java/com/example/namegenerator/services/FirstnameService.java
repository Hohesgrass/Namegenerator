package com.example.namegenerator.services;

import com.example.namegenerator.entities.Firstname;
import com.example.namegenerator.repositories.FirstnameRepository;

import java.util.List;

public class FirstnameService {

    private final FirstnameRepository firstnameRepository;

    public FirstnameService(FirstnameRepository firstnameRepository) {
        this.firstnameRepository = firstnameRepository;
    }

    public List<Firstname> getAllFirstnames() {
        return firstnameRepository.findAll();
    }
}
