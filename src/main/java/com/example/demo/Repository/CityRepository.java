package com.example.demo.Repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.City;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {

    @SuppressWarnings("unchecked")
	City save(City city); // save and update
    Optional<City> findById(Long id); // select * from city where id = :id;
    List<City> findAllByName(String name); //select * from city where name = :name
}
