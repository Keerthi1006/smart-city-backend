package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String services;
    private String infrastructure;
    private String amenities;

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getServices() {
        return services;
    }

    public String getInfrastructure() {
        return infrastructure;
    }

    public String getAmenities() {
        return amenities;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setServices(String services) {
        this.services = services;
    }

    public void setInfrastructure(String infrastructure) {
        this.infrastructure = infrastructure;
    }

    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }
}