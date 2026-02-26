package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.CityRepository;
import com.example.demo.model.City;

@Service
public class CityService {

    CityRepository CityRepository;
    @Autowired
    public CityService(CityRepository cityRepository) {
        this.CityRepository = cityRepository;
    }

    public City addCity(	City city) {
        return CityRepository.save(city);
    }

}
