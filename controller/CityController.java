package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.City;
import com.example.demo.service.CityService;

@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("/api/cities")
public class CityController {

    @Autowired
    private CityService service;

    @GetMapping
    public List<City> getCities() {
        return service.getAllCities();
    }

    @PostMapping
    public City addCity(@RequestBody City city) {
        return service.saveCity(city);
    }

    @DeleteMapping("/{id}")
    public void deleteCity(@PathVariable Long id) {
        service.deleteCity(id);
    }
}