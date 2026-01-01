package com.example.demo.dto;

public class CustomerDTO {
    private Long id;
    private String name;

    private String drivingLicence;

    public CustomerDTO(Long id, String name, String drivingLicence) {
        this.id = id;
        this.name = name;
        this.drivingLicence = drivingLicence;
    }

    // Getters and setters

    public String getDrivingLicence() { return drivingLicence; }

    public void setDrivingLicence() { this.drivingLicence = drivingLicence; }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
} 