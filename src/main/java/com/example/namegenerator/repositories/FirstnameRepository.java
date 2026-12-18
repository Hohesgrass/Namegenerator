package com.example.namegenerator.repositories;

import com.example.namegenerator.entities.Firstname;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

public interface FirstnameRepository extends Repository<Firstname, Integer> {
    Firstname save(Firstname firstname);

    Optional<Firstname> findById(Integer id);


    List<Firstname> findAll();
}
