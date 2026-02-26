package com.example.demo.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.demo.model.City;
import com.example.demo.service.CityService;

@Controller
public class CityController {

	@Autowired
    CityService cityService;
    
    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    public City saveCity(City city) {
        return cityService.addCity(city);
    }

}
