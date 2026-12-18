package com.example.namegenerator.services;

import com.example.namegenerator.entities.Lastname;
import com.example.namegenerator.repositories.LastnameRepository;

import java.util.List;

public class LastnameService {

    private final LastnameRepository lastnameRepository;

    public LastnameService(LastnameRepository lastnameRepository) {
        this.lastnameRepository = lastnameRepository;
    }

    public List<Lastname> getAllLastnames() {
        return lastnameRepository.findAll();
    }
}
