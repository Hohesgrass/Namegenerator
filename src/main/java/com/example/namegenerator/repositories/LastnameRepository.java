package com.example.namegenerator.repositories;

import com.example.namegenerator.entities.Firstname;
import com.example.namegenerator.entities.Lastname;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

public interface LastnameRepository extends Repository<Lastname, Integer> {
    Lastname save(Lastname lastname);

    Optional<Lastname> findById(Integer id);

    List<Lastname> findAll();
}