package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.City;
import com.example.demo.repository.CityRepository;

@Service
public class CityService {

    @Autowired
    private CityRepository repo;

    // Get all cities
    public List<City> getAllCities() {
        return repo.findAll();
    }

    // Save city
    public City saveCity(City city) {
        return repo.save(city);
    }

    // Delete city
    public void deleteCity(Long id) {
        repo.deleteById(id);
    }
}